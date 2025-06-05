package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.entity.User;
import java.util.UUID;
import com.rewheel.apiservice.dto.FriendshipDTO;
import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.enums.FriendshipStatus;
import com.rewheel.apiservice.exception.InvalidEnums;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class FriendshipMapper {
    public static FriendshipDTO mapToDTO(Friendship friendship) {
        return FriendshipDTO.builder()
                .user(UserMapper.mapOnlyUser(friendship.getUser()))
                .friend(UserMapper.mapOnlyUser(friendship.getFriend()))
                .status(friendship.getStatus())
                .build();
    }

    public static Friendship mapToEntity(FriendshipDTO friendshipDTO) {
        return Friendship.builder()
                .user(UserMapper.mapToEntity(friendshipDTO.getUser()))
                .friend(UserMapper.mapToEntity(friendshipDTO.getFriend()))
                .status(friendshipDTO.getStatus())
                .build();
    }

    public static List<FriendshipDTO> mapToDTOList(List<Friendship> friends) {
        return friends.stream()
                .map(FriendshipMapper::mapToDTO)
                .collect(Collectors.toList());
    }

    /** Returns the friendship as seen by the given user, so "friend" is always the other person. */
    public static FriendshipDTO mapToDTOFor(UUID userUuid, Friendship friendship) {
        User other = otherUser(userUuid, friendship);
        User self = other == friendship.getFriend() ? friendship.getUser() : friendship.getFriend();
        return FriendshipDTO.builder()
                .user(UserMapper.mapOnlyUser(self))
                .friend(UserMapper.mapOnlyUser(other))
                .status(friendship.getStatus())
                .build();
    }

    public static User otherUser(UUID userUuid, Friendship friendship) {
        return friendship.getUser().getUuid().equals(userUuid) ? friendship.getFriend() : friendship.getUser();
    }
    public static List<Friendship> mapToEntityList(List<FriendshipDTO> friendsDTOS) {
        return friendsDTOS.stream()
                .map(FriendshipMapper::mapToEntity)
                .collect(Collectors.toList());
    }

    public static FriendshipStatus statusParser(String status) {
        try {
            return FriendshipStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidEnums("Invalid status: " + status);
        }
    }


}
