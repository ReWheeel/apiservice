package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.FriendshipDTO;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.FriendshipStatus;
import com.rewheel.apiservice.exception.InvalidArgument;
import com.rewheel.apiservice.exception.ResourceNotFound;

import com.rewheel.apiservice.mapper.FriendshipMapper;
import com.rewheel.apiservice.mapper.UserMapper;
import com.rewheel.apiservice.repository.FriendshipRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.FriendshipService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FriendshipServiceImpl implements FriendshipService {
    private final FriendshipRepository friendshipRepository;
    private final UserRepository userRepository;

    @Override
    public Page<FriendshipDTO> getAllFriendships(int page) {
        int size = 10;
        Page<Friendship> friendships = friendshipRepository.findAll(PageRequest.of(page, size));
        return friendships.map(FriendshipMapper::mapToDTO);

    }


    @Override
    public FriendshipDTO sendFriendshipRequest(UUID userFrom, UUID userTo) {
        if (userFrom.equals(userTo)) {
            throw new InvalidArgument("You cannot send a friend request to yourself");
        }
        return friendshipRepository.hasFriendship(userFrom, userTo)
                .map(FriendshipMapper::mapToDTO)
                .orElseGet(() -> createFriendship(userFrom, userTo));
    }

    @Override
    public FriendshipDTO acceptFriendshipRequest(UUID userFrom, UUID userTo) {
        //* In this case userFrom is the one who is accepting the request
        //* In this case userTo is the one who sent the request that appears in your menu
        Friendship existingFriendship = friendshipRepository.hasFriendship(userFrom, userTo)
                .orElseThrow(() -> new ResourceNotFound("Friendship does not exist"));
        if (existingFriendship.getStatus() == FriendshipStatus.PENDING &&
                existingFriendship.getStatusDetail().equals("PENDING-"+userFrom)) {

                existingFriendship.setStatus(FriendshipStatus.ACCEPTED);
                existingFriendship.setStatusDetail(FriendshipStatus.ACCEPTED.name());
                friendshipRepository.save(existingFriendship);
                return FriendshipMapper.mapToDTO(existingFriendship);

            } else {
                throw new ResourceNotFound("Friendship already accepted or rejected");
        }
    }

    @Override
    @Transactional
    public String rejectFriendshipRequest(UUID userFrom, UUID userTo) {
        Friendship existingFriendship = friendshipRepository.hasFriendship(userFrom, userTo)
                .orElseThrow(() -> new ResourceNotFound("Friendship does not exist"));
        if (existingFriendship.getStatus() == FriendshipStatus.PENDING &&
                existingFriendship.getStatusDetail().equals("PENDING-"+userFrom)) {
//                existingFriendship.setStatus(FriendshipStatus.REJECTED);
            friendshipRepository.deleteFriendshipByUuid(existingFriendship.getUuid());
            return "The friendship has been successfully rejected";
            } else {
            throw new ResourceNotFound("Friendship already accepted or rejected");
            }
    }

    @Override
    @Transactional
    public String deleteFriendshipRequest(UUID userFrom, UUID userTo) {
        Friendship existingFriendship = friendshipRepository.hasFriendship(userFrom, userTo)
                .orElseThrow(() -> new ResourceNotFound("Friendship does not exist"));

        if (existingFriendship.getStatus() == FriendshipStatus.ACCEPTED) {
            friendshipRepository.deleteFriendshipByUuid(existingFriendship.getUuid());
            friendshipRepository.flush();
            return "The friendship has been successfully deleted.";
        } else {
            throw new ResourceNotFound("Friendship already rejected");
        }
    }

    @Override
    public List<FriendshipDTO> getAllMyFriendships(UUID userUUID) {
        List<Friendship> allMyFriends = friendshipRepository.findAllMyFriends(userUUID);
        return allMyFriends.stream().map(friendship -> FriendshipMapper.mapToDTOFor(userUUID, friendship)).toList();
    }

    @Override
    public List<FriendshipDTO> getAllPendingFriendships(UUID userUUID) {
        List<Friendship> allMyPendingFriends = friendshipRepository.findAllMyPendingFriends(userUUID);
        return allMyPendingFriends.stream().map(friendship -> FriendshipMapper.mapToDTOFor(userUUID, friendship)).toList();
    }

    @Override
    public List<UserDTO> leaderBoard(UUID userUUID) {
        Optional<User> optionalUser = userRepository.findByUuid(userUUID);
        if (optionalUser.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        User user = optionalUser.get();

        List<User> friends = Optional.ofNullable(friendshipRepository.findAllMyFriends(userUUID))
                .orElse(Collections.emptyList())
                .stream()
                .map(friendship -> FriendshipMapper.otherUser(userUUID, friendship))
                .collect(Collectors.toList());

        friends.add(user);

        List<User> topUsers = friends.stream()
                .sorted((u1, u2) -> {
                    BigInteger points1 = Optional.ofNullable(u1.getPoints()).orElse(BigInteger.ZERO);
                    BigInteger points2 = Optional.ofNullable(u2.getPoints()).orElse(BigInteger.ZERO);
                    return points2.compareTo(points1);
                })
                .limit(20)
                .toList();

        return UserMapper.maptoDTOListOnlyUser(topUsers);
    }



    public FriendshipDTO createFriendship(UUID userFrom, UUID userTo) {
        FriendshipStatus friendshipStatus = FriendshipStatus.valueOf("PENDING");

        //* This user is the one who is sending the request
        User userFromEntity = userRepository.findByUuid(userFrom)
                .orElseThrow(() -> new ResourceNotFound("User with UUID " + userFrom + " not found"));

        //* This user is the one who is receiving the request
        User userToEntity = userRepository.findByUuid(userTo)
                .orElseThrow(() -> new ResourceNotFound("User with UUID " + userTo + " not found"));


        Friendship newFriendship = Friendship.builder()
                .user(userFromEntity)
                .statusDetail(friendshipStatus.name() + "-"+  userToEntity.getUuid())
                .friend(userToEntity)
                .status(friendshipStatus)
                .build();

        friendshipRepository.save(newFriendship);

        return FriendshipMapper.mapToDTO(newFriendship);
    }


    @Override
    public List<UserDTO> getAllUserUnknown(UUID userUUID) {
        List<User> allUsers = userRepository.findAll();
        List<UUID> friendUUIDs = friendshipRepository.findAllMyFriends(userUUID)
                .stream()
                .map(friendship -> FriendshipMapper.otherUser(userUUID, friendship).getUuid())
                .collect(Collectors.toList());

        List<User> unknownUsers = allUsers.stream()
                .filter(user -> !friendUUIDs.contains(user.getUuid()) && !user.getUuid().equals(userUUID))
                .collect(Collectors.toList());

        return UserMapper.maptoDTOListOnlyUser(unknownUsers);
    }
}
