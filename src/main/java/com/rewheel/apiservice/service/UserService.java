package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.UserDTO;
import org.springframework.data.domain.Page;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

public interface UserService {
    UserDTO createUser(UserDTO userDTO);
    UserDTO getUserByUUID(UUID uuid);
    UserDTO updateUser(UserDTO userDTO, UUID uuid);
    String deleteUser(UUID uuid);
    String updateUserPoints(UUID uuid, BigInteger points);
    Page<UserDTO> getAllUsers(int page);
    UserDTO getMeByEmail(String username);

    List<UserDTO> searchUser(String search);

    UserDTO changeRole(UUID uuid, String role);


    List<UserDTO> getAllUsersForSearch();

}
