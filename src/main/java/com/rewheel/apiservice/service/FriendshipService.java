package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.FriendshipDTO;

import java.util.List;
import java.util.UUID;

public interface FriendshipService {
    FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status);

    List<FriendshipDTO> getAllFriendships(UUID userUUID);

    List<FriendshipDTO> getAllPendingFriendships(UUID userUUID);
}
