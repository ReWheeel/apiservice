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
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
    public FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status) {
        Friendship existingFriendship = friendshipRepository.hasFriendship(userFrom, userTo);
        if(status.equals("REJECTED") && existingFriendship != null){
            friendshipRepository.delete(existingFriendship);
            return FriendshipMapper.mapToDTO(existingFriendship);
        }
        if (existingFriendship != null) {
            switch (existingFriendship.getStatus()) {
                case PENDING:
                    if ("ACCEPTED".equalsIgnoreCase(status)) {
                        existingFriendship.setStatus(FriendshipStatus.ACCEPTED);
                    } else if ("REJECTED".equalsIgnoreCase(status)) {
                        existingFriendship.setStatus(FriendshipStatus.REJECTED);
                        friendshipRepository.delete(existingFriendship);
                    } else {
                        throw new InvalidArgument("Check the status of the friendship");
                    }
                    friendshipRepository.save(existingFriendship);
                    return FriendshipMapper.mapToDTO(existingFriendship);
                case ACCEPTED:
                    throw new ResourceNotFound("Friendship already accepted");
                case REJECTED:
                    throw new ResourceNotFound("Friendship was rejected previously");
                default:
                    throw new InvalidArgument("Unexpected friendship status");
            }
        }
        return createFriendship(userFrom, userTo);
    }

    @Override
    public List<FriendshipDTO> getAllMyFriendships(UUID userUUID) {
        List<Friendship> allMyFriends = friendshipRepository.findAllMyFriends(userUUID);
        return FriendshipMapper.mapToDTOListWithoutFriendships(allMyFriends);
    }

    @Override
    public List<FriendshipDTO> getAllPendingFriendships(UUID userUUID) {
        List<Friendship> allMyPendingFriends = friendshipRepository.findAllMyPendingFriends(userUUID);
        return FriendshipMapper.mapToDTOListWithoutFriendships(allMyPendingFriends);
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
                .map(Friendship::getFriend)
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
        User userToEntity = userRepository.findByUuid(userTo)
                .orElseThrow(() -> new ResourceNotFound("User with UUID " + userTo + " not found"));

        User userFromEntity = userRepository.findByUuid(userFrom)
                .orElseThrow(() -> new ResourceNotFound("User with UUID " + userFrom + " not found"));
        Friendship newFriendship = Friendship.builder()
                .user(userFromEntity)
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
                .map(friendship -> friendship.getFriend().getUuid())
                .collect(Collectors.toList());

        List<User> unknownUsers = allUsers.stream()
                .filter(user -> !friendUUIDs.contains(user.getUuid()) && !user.getUuid().equals(userUUID))
                .collect(Collectors.toList());

        return UserMapper.maptoDTOListOnlyUser(unknownUsers);
    }
}
