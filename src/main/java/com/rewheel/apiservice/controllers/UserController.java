package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.USER_BASE_PATH;

@RestController
@RequiredArgsConstructor
@RequestMapping(USER_BASE_PATH)
public class UserController {
    private final UserService userService;

    @GetMapping("/all")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<UserDTO>> getAllUsers(@RequestParam(defaultValue = "0") int page)
    {
        return ResponseEntity.ok(userService.getAllUsers(page));
    }

    @GetMapping("/allForSearch")
    public ResponseEntity<List<UserDTO>> getUserSearch()
    {
        return ResponseEntity.ok(userService.getAllUsersForSearch());
    }

    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        UserDTO createdUser = userService.createUser(userDTO);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<UserDTO> getUserByUUID(@PathVariable UUID uuid) {
        UserDTO user = userService.getUserByUUID(uuid);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<UserDTO> updateUser(@RequestBody UserDTO userDTO, @PathVariable UUID uuid) {
        UserDTO updatedUser = userService.updateUser(userDTO, uuid);
        return ResponseEntity.ok(updatedUser);
    }
    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<String> deleteUser(@PathVariable UUID uuid) {
        String message = userService.deleteUser(uuid);
        return ResponseEntity.ok(message);
    }

    @PutMapping("/{uuid}/points")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> updateUserPoints(@PathVariable UUID uuid, @RequestParam BigInteger points) {
        String updatedUser = userService.updateUserPoints(uuid, points);
        return ResponseEntity.ok(updatedUser);
    }



}
