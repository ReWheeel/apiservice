package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.FriendshipDTO;

import java.util.UUID;

public interface FriendshipService {
    FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status);


}
