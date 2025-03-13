package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.FriendshipDTO;
import com.rewheel.apiservice.dto.UserDTO;

import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.mapper.FriendshipMapper;
import com.rewheel.apiservice.mapper.UserMapper;
import com.rewheel.apiservice.repository.FriendshipRepository;
import com.rewheel.apiservice.service.FriendshipService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FriendshipServiceImpl implements FriendshipService {
    private FriendshipRepository friendshipRepository;

    @Override
    public FriendshipDTO addFriendship(UUID userFrom, UUID userTo, String status) {

        return null;
    }

}
