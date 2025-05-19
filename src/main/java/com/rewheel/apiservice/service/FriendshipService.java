package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.FriendshipDTO;
import com.rewheel.apiservice.dto.UserDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface FriendshipService {
    Page<FriendshipDTO> getAllFriendships(int page);

    FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status);

    FriendshipDTO sendFriendshipRequest(UUID userFrom, UUID userTo);
    FriendshipDTO acceptFriendshipRequest(UUID userFrom, UUID userTo);

    String rejectFriendshipRequest(UUID userFrom, UUID userTo);

    String deleteFriendshipRequest(UUID userFrom, UUID userTo);
    List<FriendshipDTO> getAllMyFriendships(UUID userUUID);

    List<FriendshipDTO> getAllPendingFriendships(UUID userUUID);

    List<UserDTO> leaderBoard(UUID userUUID);

    List<UserDTO> getAllUserUnknown(UUID userUUID);
}
