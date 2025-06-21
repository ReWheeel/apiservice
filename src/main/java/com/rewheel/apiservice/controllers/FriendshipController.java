package com.rewheel.apiservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.dto.FriendshipDTO;
import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.service.FriendshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.FRIENDSHIP_BASE_PATH;

@Tag(name = "Friendships", description = "Friend requests, friends and leaderboard")
@RestController
@RequiredArgsConstructor
@RequestMapping(FRIENDSHIP_BASE_PATH)
public class FriendshipController {
    private final FriendshipService friendshipService;


    @Operation(summary = "List every friendship, 10 per page")
    @GetMapping("/getAllFriendships")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<FriendshipDTO>> getAllFriendships(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(friendshipService.getAllFriendships(page));
    }

    @Operation(summary = "List your friends")
    @GetMapping("/getAllMyFriendships/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<FriendshipDTO>> getAllMyFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllMyFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @Operation(summary = "List the requests you have received")
    @GetMapping("/getAllMyPendingFriendships/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<FriendshipDTO>> getAllPendingFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllPendingFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @Operation(summary = "Send a friend request")
    @PostMapping("/sendFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<FriendshipDTO> sendFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        FriendshipDTO friendship = friendshipService.sendFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @Operation(summary = "Accept a friend request")
    @PostMapping("/acceptFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<FriendshipDTO> acceptFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        FriendshipDTO friendship = friendshipService.acceptFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @Operation(summary = "Reject a friend request")
    @PostMapping("/rejectFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<String> rejectFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        String friendship = friendshipService.rejectFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @Operation(summary = "Remove a friend")
    @DeleteMapping("/deleteFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<String> deleteFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        String friendshipMessage = friendshipService.deleteFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendshipMessage);
    }


    @Operation(summary = "Rank yourself and your friends by points")
    @GetMapping("/leaderBoard/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<UserDTO>> leaderBoard(@PathVariable UUID uuid) {
        List<UserDTO> leaderboard = friendshipService.leaderBoard(uuid);
        return ResponseEntity.ok(leaderboard);
    }
    @Operation(summary = "List the users who are not your friends yet")
    @GetMapping("/getAllUserUnknown/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<UserDTO>> getAllUserUnknown(@PathVariable UUID uuid) {
        List<UserDTO> users = friendshipService.getAllUserUnknown(uuid);
        return ResponseEntity.ok(users);
    }
}

