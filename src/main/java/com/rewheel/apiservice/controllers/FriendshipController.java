package com.rewheel.apiservice.controllers;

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
    public ResponseEntity<Page<FriendshipDTO>> getAllFriendships(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(friendshipService.getAllFriendships(page));
    }

    @GetMapping("/getAllMyFriendships/{uuid}")
    public ResponseEntity<List<FriendshipDTO>> getAllMyFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllMyFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @GetMapping("/getAllMyPendingFriendships/{uuid}")
    public ResponseEntity<List<FriendshipDTO>> getAllPendingFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllPendingFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @PostMapping("/sendFriendshipRequest/{userFrom}/{userTo}")
    public ResponseEntity<FriendshipDTO> sendFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        FriendshipDTO friendship = friendshipService.sendFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @PostMapping("/acceptFriendshipRequest/{userFrom}/{userTo}")
    public ResponseEntity<FriendshipDTO> acceptFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        FriendshipDTO friendship = friendshipService.acceptFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @PostMapping("/rejectFriendshipRequest/{userFrom}/{userTo}")
    public ResponseEntity<String> rejectFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        String friendship = friendshipService.rejectFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendship);
    }
    @DeleteMapping("/deleteFriendshipRequest/{userFrom}/{userTo}")
    public ResponseEntity<String> deleteFriendshipRequest(@PathVariable UUID userFrom, @PathVariable UUID userTo) {
        String friendshipMessage = friendshipService.deleteFriendshipRequest(userFrom, userTo);
        return ResponseEntity.ok(friendshipMessage);
    }

    @PostMapping("/addFriendship/{userFrom}/{userTo}")
    public ResponseEntity<FriendshipDTO> addFriendship(@PathVariable UUID userFrom, @PathVariable UUID userTo, @RequestParam String status) {
        FriendshipDTO friendship = friendshipService.addFriendship(userFrom, userTo, status);
        return ResponseEntity.ok(friendship);
    }

    @GetMapping("/leaderBoard/{uuid}")
    public ResponseEntity<List<UserDTO>> leaderBoard(@PathVariable UUID uuid) {
        List<UserDTO> leaderboard = friendshipService.leaderBoard(uuid);
        return ResponseEntity.ok(leaderboard);
    }
    @GetMapping("/getAllUserUnknown/{uuid}")
    public ResponseEntity<List<UserDTO>> getAllFriendships(@PathVariable UUID uuid) {
        List<UserDTO> users = friendshipService.getAllUserUnknown(uuid);
        return ResponseEntity.ok(users);
    }
}

