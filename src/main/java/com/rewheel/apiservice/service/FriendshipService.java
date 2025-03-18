package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.FriendshipDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface FriendshipService {
    Page<FriendshipDTO> getAllFriendships(int page);

    FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status);

    List<FriendshipDTO> getAllMyFriendships(UUID userUUID);

    List<FriendshipDTO> getAllPendingFriendships(UUID userUUID);
}
