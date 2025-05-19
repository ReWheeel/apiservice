package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.auth.RegisterDTO;
import com.rewheel.apiservice.entity.User;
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
    //* I see in famous projects like spring boot, they use this pattern to convert objects to DTOs and vice versa.
    //* ItsDragon99(Oliver)
    public static UserDTO mapToDTO(User user) {
        UserDTO userDTO = mapWithoutFriendshipsToDTO(user);
//        userDTO.setFriendships(user.getFriendships() != null ? FriendshipMapper.mapToDTOListWithoutFriendships(user.getFriendships()) : null);
        userDTO.setRoutes(user.getRoutes() != null ? RouteMapper.mapToRouteDTOList(user.getRoutes()) : null);
        userDTO.setSuscription(user.getSuscription() != null ? SuscriptionMapper.mapToDTO(user.getSuscription()) : null);

        //! Validar que userEvents no sea nulo antes de mapear
//        if (user.getUserEvents() != null) {
//            userDTO.setEvents(user.getUserEvents().stream()
//                    .map(userEvent -> EventMapper.mapToDTO(userEvent.getEvent()))
//                    .collect(Collectors.toList()));
//        }

        return userDTO;
    }


    public static UserDTO mapWithoutFriendshipsToDTO(User user) {
        return UserDTO.builder()
                .uuid(user.getUuid())
                .email(user.getEmail())
                .points(user.getPoints())
                .role(user.getRole())
                .phone(user.getPhone())
                .name(user.getName())
                .nickname(user.getNickname())
                .photo(user.getPhoto())
                .build();
    }


    public static UserDTO mapOnlyUser(User user) {
        return UserDTO.builder()
                .uuid(user.getUuid())
                .email(user.getEmail())
                .points(user.getPoints())
                .role(user.getRole())
                .phone(user.getPhone())
                .name(user.getName())
                .nickname(user.getNickname())
                .photo(user.getPhoto())
                .build();
    }

    public static User mapToEntity(UserDTO userDTO) {
        return User.builder()
                .uuid(userDTO.getUuid())
                .email(userDTO.getEmail())
                .points(userDTO.getPoints())
                .phone(userDTO.getPhone())
                .name(userDTO.getName())
                .nickname(userDTO.getNickname())
                .role(getRole(userDTO.getRole().name()))
                .photo(userDTO.getPhoto())
                .build();
    }
    public static User mapUpdateToEntity(User user, UserDTO userDTO) {
        user.setEmail(userDTO.getEmail() != null && !userDTO.getEmail().isEmpty() ? userDTO.getEmail() : user.getEmail());
        user.setPoints(userDTO.getPoints() != null ? userDTO.getPoints() : user.getPoints());
        user.setRole(userDTO.getRole() != null && !userDTO.getRole().name().isEmpty() ? getRole(userDTO.getRole().name()) : user.getRole());
        user.setPhone(userDTO.getPhone() != null && !userDTO.getPhone().isEmpty() ? userDTO.getPhone() : user.getPhone());
        user.setName(userDTO.getName() != null && !userDTO.getName().isEmpty() ? userDTO.getName() : user.getName());
        user.setNickname(userDTO.getNickname() != null && !userDTO.getNickname().isEmpty() ? userDTO.getNickname() : user.getNickname());
        user.setPhoto(userDTO.getPhoto() != null && !userDTO.getPhoto().isEmpty() ? userDTO.getPhoto() : user.getPhoto());
        return user;
    }

    public static  User mapRegisterToEntity(RegisterDTO registerDTO) {
        return User.builder()
                .role(UserRole.USER)
                .name(registerDTO.getName())
                .email(registerDTO.getEmail())
                .password(registerDTO.getPassword())
                .build();
    }
    public static List<UserDTO> mapToDTOList(List<User> users) {
        return users.stream()
                .map(UserMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static List<UserDTO> maptoDTOListOnlyUser(List<User> users) {
        return users.stream()
                .map(UserMapper::mapOnlyUser)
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
