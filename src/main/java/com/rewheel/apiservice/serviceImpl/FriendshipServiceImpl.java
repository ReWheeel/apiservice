package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.FriendshipDTO;

import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.FriendshipStatus;
import com.rewheel.apiservice.exception.InvalidArgument;
import com.rewheel.apiservice.exception.ResourceNotFound;

import com.rewheel.apiservice.mapper.FriendshipMapper;
import com.rewheel.apiservice.repository.FriendshipRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.FriendshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FriendshipServiceImpl implements FriendshipService {
    private FriendshipRepository friendshipRepository;
    private UserRepository userRepository;

    @Override
    public FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status) {
        Optional<Friendship> existingFriendship = friendshipRepository
                                                        .hasFriendship(userFrom, userTo);
        if (existingFriendship.isPresent()) {
            Friendship friendship = existingFriendship.get();
            switch (friendship.getStatus()) {
                case PENDING:
                    if ("ACCEPTED".equalsIgnoreCase(status)) {
                        friendship.setStatus(FriendshipStatus.ACCEPTED);
                    } else if ("REJECTED".equalsIgnoreCase(status)) {
                        friendship.setStatus(FriendshipStatus.REJECTED);
                        friendshipRepository.delete(friendship);
                    } else {
                        throw new InvalidArgument("Check the status of the friendship");
                    }
                    friendshipRepository.save(friendship);
                    return FriendshipMapper.mapToDTO(friendship);
                case ACCEPTED:
                    throw new ResourceNotFound("Friendship already accepted");
                case REJECTED:
                    throw new ResourceNotFound("Friendship was rejected previously");
                default:
                    throw new InvalidArgument("Unexpected friendship status");
            }
        }

        return createFriendship(userFrom, userTo, status);
    }

    @Override
    public List<FriendshipDTO> getAllFriendships(UUID userUUID) {
        List<Friendship> allMyFriends = friendshipRepository.findAllMyFriends(userUUID);

        if (allMyFriends.isEmpty()) {
            throw new ResourceNotFound("No friends found for user with UUID " + userUUID);
        }

        return FriendshipMapper.mapToDTOList(allMyFriends);
    }

    @Override
    public List<FriendshipDTO> getAllPendingFriendships(UUID userUUID) {
        List<Friendship> allMyPendingFriends = friendshipRepository.findAllMyPendingFriends(userUUID);

        if (allMyPendingFriends.isEmpty()) {
            throw new ResourceNotFound("No pending friends found for user with UUID " + userUUID);
        }

        return FriendshipMapper.mapToDTOList(allMyPendingFriends);
    }

    private FriendshipDTO createFriendship(UUID userFrom, UUID userTo, String status) {
        FriendshipStatus friendshipStatus = FriendshipStatus.valueOf(status.toUpperCase());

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


}
