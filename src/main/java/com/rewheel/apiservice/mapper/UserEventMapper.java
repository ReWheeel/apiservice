package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.UserEventDTO;
import com.rewheel.apiservice.entity.UserEvent;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserEventMapper {
    public static UserEventDTO mapToDTO(UserEvent userEvent) {
        return UserEventDTO.builder()
                .user(userEvent.getUser() != null ? UserMapper.mapWithoutFriendshipsToDTO(userEvent.getUser()) : null)
                .event(userEvent.getEvent() != null ? EventMapper.mapToDTO(userEvent.getEvent()) : null)
                .build();
    }

    public static UserEvent mapToEntity(UserEventDTO userEventDTO) {
        return UserEvent.builder()
                .user(userEventDTO.getUser() != null ? UserMapper.mapToEntity(userEventDTO.getUser()) : null)
                .event(userEventDTO.getEvent() != null ? EventMapper.mapToEntity(userEventDTO.getEvent()) : null)
                .build();
    }
    public static UserEvent mapUpdateToEntity(UserEvent userEvent, UserEventDTO userEventDTO) {
        userEvent.setUser(userEventDTO.getUser() != null ? UserMapper.mapToEntity(userEventDTO.getUser()) : userEvent.getUser());
        userEvent.setEvent(userEventDTO.getEvent() != null ? EventMapper.mapToEntity(userEventDTO.getEvent()) : userEvent.getEvent());
        return userEvent;
    }

    public static List<UserEventDTO> mapToDTOList(List<UserEvent> userEvents) {
        return userEvents.stream()
                .map(UserEventMapper::mapToDTO)
                .collect(Collectors.toList());
    }

    public static List<UserEvent> mapToEntityList(List<UserEventDTO> userEventDTOs) {
        return userEventDTOs.stream()
                .map(UserEventMapper::mapToEntity)
                .collect(Collectors.toList());
    }
}