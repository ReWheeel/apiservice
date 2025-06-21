package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.exception.ErrorDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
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

@Tag(name = "Users", description = "Profiles")
@RestController
@RequiredArgsConstructor
@RequestMapping(USER_BASE_PATH)
public class UserController {
    private final UserService userService;

    @Operation(summary = "List users, 10 per page")
    @GetMapping("/all")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<UserDTO>> getAllUsers(@RequestParam(defaultValue = "0") int page)
    {
        return ResponseEntity.ok(userService.getAllUsers(page));
    }

    @Operation(summary = "List the users shown in the friend search")
    @GetMapping("/allForSearch")
    public ResponseEntity<List<UserDTO>> getUserSearch()
    {
        return ResponseEntity.ok(userService.getAllUsersForSearch());
    }

    @Operation(summary = "Create a user")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        UserDTO createdUser = userService.createUser(userDTO);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @Operation(summary = "Get a profile")
    @GetMapping("/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<UserDTO> getUserByUUID(@PathVariable UUID uuid) {
        UserDTO user = userService.getUserByUUID(uuid);
        return ResponseEntity.ok(user);
    }

    @Operation(summary = "Update a profile", description = "Fields left out keep their value.")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "409", description = "The nickname or phone is already in use", content = @Content(schema = @Schema(implementation = ErrorDetails.class)))
    @PutMapping("/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<UserDTO> updateUser(@RequestBody UserDTO userDTO, @PathVariable UUID uuid) {
        UserDTO updatedUser = userService.updateUser(userDTO, uuid);
        return ResponseEntity.ok(updatedUser);
    }
    @Operation(summary = "Delete an account")
    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<String> deleteUser(@PathVariable UUID uuid) {
        String message = userService.deleteUser(uuid);
        return ResponseEntity.ok(message);
    }

    @Operation(summary = "Set the points of a user")
    @PutMapping("/{uuid}/points")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> updateUserPoints(@PathVariable UUID uuid, @RequestParam BigInteger points) {
        String updatedUser = userService.updateUserPoints(uuid, points);
        return ResponseEntity.ok(updatedUser);
    }



}
