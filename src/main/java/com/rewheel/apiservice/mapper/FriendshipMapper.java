package com.rewheel.apiservice.mapper;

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
                .user(UserMapper.mapWithoutFriendshipsToDTO(friendship.getUser()))
                .friend(UserMapper.mapWithoutFriendshipsToDTO(friendship.getFriend()))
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

    public static List<FriendshipDTO> mapToDTOListWithoutFriendships(List<Friendship> friends) {
        return friends.stream()
                .map(friendship -> FriendshipDTO.builder()
                        .user(UserMapper.mapWithoutFriendshipsToDTO(friendship.getUser()))
                        .friend(UserMapper.mapWithoutFriendshipsToDTO(friendship.getFriend()))
                        .status(friendship.getStatus())
                        .build())
                .collect(Collectors.toList());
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
