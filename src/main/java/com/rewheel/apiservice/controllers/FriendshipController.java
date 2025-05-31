package com.rewheel.apiservice.controllers;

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

@RestController
@RequiredArgsConstructor
@RequestMapping(FRIENDSHIP_BASE_PATH)
public class FriendshipController {
    private final FriendshipService friendshipService;


    @GetMapping("/getAllFriendships")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<FriendshipDTO>> getAllFriendships(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(friendshipService.getAllFriendships(page));
    }

    @GetMapping("/getAllMyFriendships/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<FriendshipDTO>> getAllMyFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllMyFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @GetMapping("/getAllMyPendingFriendships/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<FriendshipDTO>> getAllPendingFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllPendingFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @PostMapping("/sendFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<FriendshipDTO> sendFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        FriendshipDTO friendship = friendshipService.sendFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @PostMapping("/acceptFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<FriendshipDTO> acceptFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        FriendshipDTO friendship = friendshipService.acceptFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @PostMapping("/rejectFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<String> rejectFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        String friendship = friendshipService.rejectFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @DeleteMapping("/deleteFriendshipRequest/{userFrom}/{userTo}")
    @PreAuthorize(Access.SELF_FROM)
    public ResponseEntity<String> deleteFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        String friendshipMessage = friendshipService.deleteFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendshipMessage);
    }


    @GetMapping("/leaderBoard/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<UserDTO>> leaderBoard(@PathVariable UUID uuid) {
        List<UserDTO> leaderboard = friendshipService.leaderBoard(uuid);
        return ResponseEntity.ok(leaderboard);
    }
    @GetMapping("/getAllUserUnknown/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<UserDTO>> getAllUserUnknown(@PathVariable UUID uuid) {
        List<UserDTO> users = friendshipService.getAllUserUnknown(uuid);
        return ResponseEntity.ok(users);
    }
}

