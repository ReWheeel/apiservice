package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = User.builder()
                .nickname(userDTO.getNickname())
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .password(userDTO.getPassword())
                .phone(userDTO.getPhone())
                .points(userDTO.getPoints())
                .build();
        User savedUser = userRepository.save(user);
        return UserDTO.builder()
                .uuid(savedUser.getUuid())
                .nickname(savedUser.getNickname())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .points(savedUser.getPoints())
                .build();
    }

    @Override
    public UserDTO getUserByUUID(UUID uuid) {
        User user = userRepository.findById(uuid).orElseThrow();
        return UserDTO.builder()
                .uuid(user.getUuid())
                .nickname(user.getNickname())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .points(user.getPoints())
                .build();
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO, UUID uuid) {
        User user = userRepository.findById(uuid).orElseThrow();
        user.setNickname(userDTO.getNickname());
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPhone(userDTO.getPhone());
        user.setPoints(userDTO.getPoints());
        User savedUser = userRepository.save(user);
        return UserDTO.builder()
                .uuid(savedUser.getUuid())
                .nickname(savedUser.getNickname())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .phone(savedUser.getPhone())
                .points(savedUser.getPoints())
                .build();

    }

    @Override
    public String deleteUser(UUID uuid) {
        User user = userRepository.findById(uuid).orElseThrow();
        userRepository.delete(user);
        return
                "The user with UUID: " + uuid+ ", user:" + user.toString()
                        + " has been deleted successfully" ;
    }

    @Override
    public String updateUserPoints(UUID uuid, Integer points) {
        User user = userRepository.findById(uuid).orElseThrow();
        user.setPoints(points);
        return "The user with UUID: " + uuid + " has been updated successfully with points: " + points;
    }

    @Override
    public Page<UserDTO> getAllUsers(int page) {
        int size = 10;
        return userRepository.findAll(PageRequest.of(page, size)).map(user -> UserDTO.builder()
                .uuid(user.getUuid())
                .nickname(user.getNickname())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .points(user.getPoints())
                .build());
    }

    @Override
    public UserDTO getMeByEmail(String username) {
        User user = userRepository.findByEmail(username).orElseThrow();
        return UserDTO.builder()
                .uuid(user.getUuid())
                .nickname(user.getNickname())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .points(user.getPoints())
                .build();
    }

}
