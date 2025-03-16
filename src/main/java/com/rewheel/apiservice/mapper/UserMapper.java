package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.UserRole;
import com.rewheel.apiservice.exception.InvalidEnums;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserMapper {

    //* In this class, we have two methods: mapToDTO and mapToEntity.
    //* we will use these methods to convert User objects to UserDTO objects and vice versa.
    //* i see in famouse projects like spring boot, they use this pattern to convert objects to DTOs and vice versa.
    //* ItsDragon99(Oliver)
    public static UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .uuid(user.getUuid())
                .email(user.getEmail())
                .points(user.getPoints())
                .role(user.getRole())
                .build();
    }

    public static User mapToEntity(UserDTO userDTO) {
        return User.builder()
                .uuid(userDTO.getUuid())
                .email(userDTO.getEmail())
                .points(userDTO.getPoints())
                .role(getRole(userDTO.getRole().name()))
                .build();
    }

    public static List<UserDTO> mapToDTOList(List<User> users) {
        return users.stream()
                .map(UserMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static List<User> mapToEntityList(List<UserDTO> userDTOs) {
        return userDTOs.stream()
                .map(UserMapper::mapToEntity)
                .collect(Collectors.toList());
    }

    public static UserRole getRole(String role) {
        try {
            return UserRole.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidEnums("Invalid role: " + role);
        }
    }



}
