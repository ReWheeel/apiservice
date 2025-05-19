package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.RewardDTO;
import com.rewheel.apiservice.entity.Business;
import com.rewheel.apiservice.entity.Reward;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.RewardMapper;
import com.rewheel.apiservice.repository.BusinessRepository;
import com.rewheel.apiservice.repository.RewardRepository;
import com.rewheel.apiservice.service.RewardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RewardServiceImpl implements RewardService {
    private final RewardRepository rewardRepository;
    private final BusinessRepository businessRepository;

    @Override
    public RewardDTO createReward(RewardDTO rewardDTO) {
        Reward reward = RewardMapper.mapToEntity(rewardDTO);
        Business business = businessRepository.findByUuid(rewardDTO.getBusiness_uuid()).orElseThrow(
                () -> new ResourceNotFound("Business not found with UUID: " + reward.getBusiness().getUuid())
        );
        reward.setBusiness(business);
        return RewardMapper.mapToDTO(rewardRepository.save(reward));
    }

    @Override
    public List<RewardDTO> getAllMyRewards(UUID userUuid) {
        List<Reward> rewards = rewardRepository.findAllByUserUuid(userUuid)
                .orElseThrow(() -> new ResourceNotFound("No rewards found for user UUID: " + userUuid));
        return RewardMapper.mapToDTOList(rewards);
    }

    @Override
    public String deleteReward(UUID uuid) {
        Reward reward = rewardRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        rewardRepository.delete(reward);
        return "The reward with UUID: " + uuid+ "reward: "+ reward.toString() +  " has been deleted";
    }

    @Override
    public RewardDTO getRewardByUuid(UUID uuid) {
        Reward reward = rewardRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        return RewardMapper.mapToDTO(reward);
    }



    @Override
    public List<RewardDTO> getAllRewardsByPoints(BigDecimal points) {
        List<Reward> rewards = rewardRepository.findALlByPoints(points.toBigInteger()).orElseThrow(
                () -> new ResourceNotFound("Reward not found with points: " + points)
        );
        return RewardMapper.mapToDTOList(rewards);
    }

    @Override
    public List<RewardDTO> filterTransactionsByUser(UUID userUuid) {
        List<Reward> rewards  = rewardRepository.findRewardsNotRedeemedByUser(userUuid);
        return RewardMapper.mapToDTOList(rewards);
    }


    @Override
    public RewardDTO updateReward(RewardDTO rewardDTO, UUID uuid) {
        Reward reward = rewardRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        reward = RewardMapper.mapToUpdateEntity(reward, rewardDTO);
        return RewardMapper.mapToDTO(rewardRepository.save(reward));
    }


    @Override
    public RewardDTO updateRewardPoints(UUID uuid, BigDecimal points) {
        Reward reward = rewardRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        reward.setPoints(points.toBigInteger());
        Reward savedReward = rewardRepository.save(reward);
        return RewardMapper.mapToDTO(savedReward);
    }

    @Override
    public RewardDTO updateRewardStatus(UUID uuid, Boolean status) {
        Reward reward = rewardRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        reward.setStatus(status);
        Reward savedReward = rewardRepository.save(reward);
        return RewardMapper.mapToDTO(savedReward);
    }

    @Override
    public Page<RewardDTO> findByStatus(Boolean status, int page) {
        int size = 10;
        Page<Reward> rewards = rewardRepository.findAllByStatus(
                status, PageRequest.of(page, size)
        );
        return rewards.map(RewardMapper::mapToDTO);
    }

    @Override
    public Page<RewardDTO> getAllRewards(int page) {
        int size = 10;
        Page<Reward> rewards = rewardRepository.findAll(
                PageRequest.of(page, size)
        );
        return rewards.map(RewardMapper::mapToDTO);
    }
}
