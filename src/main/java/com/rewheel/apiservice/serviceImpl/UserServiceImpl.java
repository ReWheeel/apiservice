package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.UserRole;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.UserMapper;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = UserMapper.mapToEntity(userDTO);
        User savedUser = userRepository.save(user);
        return UserMapper.mapToDTO(savedUser);
    }

    @Override
    public UserDTO getUserByUUID(UUID uuid) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        return UserMapper.mapToDTO(user);
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO, UUID uuid) {
        User user = userRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        user = UserMapper.mapToEntity(userDTO);
//        user.setNickname(userDTO.getNickname());
//        user.setName(userDTO.getName());
//        user.setEmail(userDTO.getEmail());
//        user.setPhone(userDTO.getPhone());
//        user.setPoints(userDTO.getPoints());
        User savedUser = userRepository.save(user);
//        return UserDTO.builder()
//                .uuid(savedUser.getUuid())
//                .nickname(savedUser.getNickname())
//                .name(savedUser.getName())
//                .email(savedUser.getEmail())
//                .phone(savedUser.getPhone())
//                .points(savedUser.getPoints())
//                .build();
        return UserMapper.mapToDTO(savedUser);

    }

    @Override
    public String deleteUser(UUID uuid) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        userRepository.delete(user);
        return
                "The user with UUID: " + uuid + ", user:" + user.toString()
                        + " has been deleted successfully" ;
    }

    @Override
    public String updateUserPoints(UUID uuid, Integer points) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        user.setPoints(points);
        userRepository.save(user);
        return "The user with UUID: " + uuid + " has been updated successfully with points: " + points;
    }

    @Override
    public Page<UserDTO> getAllUsers(int page) {
        int size = 10;
//        return userRepository.findAll(PageRequest.of(page, size)).map(user -> UserDTO.builder()
//                .uuid(user.getUuid())
//                .nickname(user.getNickname())
//                .name(user.getName())
//                .email(user.getEmail())
//                .phone(user.getPhone())
//                .points(user.getPoints())
//                .build());
        Page<User> users = userRepository.findAll(PageRequest.of(page, size));
        return users.map(UserMapper::mapToDTO);
    }

    @Override
    public UserDTO getMeByEmail(String username) {
        User user = userRepository.findByEmail(username).orElseThrow(
                () -> new ResourceNotFound("User not found with email: " + username)
        );
//        return UserDTO.builder()
//                .uuid(user.getUuid())
//                .nickname(user.getNickname())
//                .name(user.getName())
//                .email(user.getEmail())
//                .phone(user.getPhone())
//                .points(user.getPoints())
//                .build();
//    }
        return UserMapper.mapToDTO(user);
    }

    @Override
    public List<UserDTO> searchUser(String search) {
        List<User> users = userRepository.search(search)
                .orElseThrow(
                        () -> new ResourceNotFound("No user found with search: " + search)
                );

        return UserMapper.mapToDTOList(users);
    }

    @Override
    public UserDTO changeRole(UUID uuid, String role) {
        User user = userRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + uuid)
        );
        UserRole transformRole = role.toUpperCase().equals("ADMIN") ? UserRole.ADMIN : UserRole.USER;
        user.setRole(transformRole);
        User savedUser = userRepository.save(user);
        return UserMapper.mapToDTO(savedUser);
    }
}
