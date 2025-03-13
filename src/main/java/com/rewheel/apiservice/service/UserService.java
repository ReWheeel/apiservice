package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.UserDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

public interface UserService {
    UserDTO createUser(UserDTO userDTO);
    UserDTO getUserByUUID(UUID uuid);
    UserDTO updateUser(UserDTO userDTO, UUID uuid);
    String deleteUser(UUID uuid);
    String updateUserPoints(UUID uuid, Integer points);
    Page<UserDTO> getAllUsers(int page);
    UserDTO getMeByEmail(String username);

    Optional<List<UserDTO>> searchUser(String search);

    UserDTO changeRole(UUID uuid, String role);
}
