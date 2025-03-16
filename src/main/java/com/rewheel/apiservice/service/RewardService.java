package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.RewardDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface RewardService {
    //* CRUD operations for Reward
    RewardDTO createReward(RewardDTO RewardDTO);
    String deleteReward(UUID uuid);

    RewardDTO getRewardByUuid(UUID uuid);
    RewardDTO getRewardByName(String name);

    List<RewardDTO> getRewardByPoints(BigDecimal points);
    List<RewardDTO> getRewardByStatus(Boolean status);
//    List<RewardDTO> getRewardByBusinessAndUuid(UUID uuid);

    RewardDTO updateReward(RewardDTO RewardDTO, UUID uuid);
    RewardDTO updateRewardPoints(UUID uuid, BigDecimal points);
    RewardDTO updateRewardStatus(UUID uuid, Boolean status);
        
    //* Get all rewards
    //* for admin and moderators
    Page<RewardDTO> findByStatus(Boolean status,int page);


}
