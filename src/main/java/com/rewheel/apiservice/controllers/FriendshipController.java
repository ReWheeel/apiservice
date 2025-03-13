package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.dto.FriendshipDTO;
import com.rewheel.apiservice.service.FriendshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.FRIENDSHIP_BASE_PATH;

@RestController
@RequiredArgsConstructor
@RequestMapping(FRIENDSHIP_BASE_PATH)
public class FriendshipController {
    private final FriendshipService friendshipService;

    @GetMapping("/getAllFriendships/{uuid}")
    public ResponseEntity<List<FriendshipDTO>> getAllFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }

    @GetMapping("/getAllPendingFriendships/{uuid}")
    public ResponseEntity<List<FriendshipDTO>> getAllPendingFriendships(@PathVariable UUID uuid) {
        List<FriendshipDTO> friendships = friendshipService.getAllPendingFriendships(uuid);
        return ResponseEntity.ok(friendships);
    }
    @PostMapping("/addFriendship/{userFrom}/{userTo}/{status}")
    public ResponseEntity<FriendshipDTO> addFriendship(@PathVariable UUID userFrom, @PathVariable UUID userTo, @PathVariable String status) {
        FriendshipDTO friendship = friendshipService.addFriendship(userFrom, userTo, status);
        return ResponseEntity.ok(friendship);
    }
    
}
