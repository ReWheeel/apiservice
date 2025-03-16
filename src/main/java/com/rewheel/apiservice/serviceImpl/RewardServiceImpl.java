package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.RewardDTO;
import com.rewheel.apiservice.entity.Reward;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.RewardMapper;
import com.rewheel.apiservice.repository.RewardRepository;
import com.rewheel.apiservice.service.RewardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RewardServiceImpl implements RewardService {
    private final RewardRepository rewardRepository;

    @Override
    public RewardDTO createReward(RewardDTO RewardDTO) {
        Reward reward = RewardMapper.mapToEntity(RewardDTO);
        Reward savedReward = rewardRepository.save(reward);
        return RewardMapper.mapToDTO(savedReward);
    }

    @Override
    public String deleteReward(UUID uuid) {
        Reward reward = rewardRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        rewardRepository.delete(reward);
        return "The reward with UUID: " + uuid+ "reward: "+ reward +  " has been deleted";
    }

    @Override
    public RewardDTO getRewardByUuid(UUID uuid) {
        Reward reward = rewardRepository.findById(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        return RewardMapper.mapToDTO(reward);
    }

    @Override
    public RewardDTO getRewardByName(String name) {
        Reward reward = rewardRepository.findByName(name).orElseThrow(
                () -> new ResourceNotFound("Reward not found with name: " + name)
        );
        return RewardMapper.mapToDTO(reward);
    }

    @Override
    public List<RewardDTO> getRewardByPoints(BigDecimal points) {
        List<Reward> rewards = rewardRepository.findALlByPoints(points.toBigInteger()).orElseThrow(
                () -> new ResourceNotFound("Reward not found with points: " + points)
        );
        return RewardMapper.mapToDTOList(rewards);
    }


    @Override
    public List<RewardDTO> getRewardByStatus(Boolean status) {
        List <Reward> rewards = rewardRepository.findAllByStatus(status).orElseThrow(
                () -> new ResourceNotFound("Reward not found with status: " + status)
        );
        return RewardMapper.mapToDTOList(rewards);
    }


    @Override
    public RewardDTO updateReward(RewardDTO RewardDTO, UUID uuid) {
        Reward reward = rewardRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + uuid)
        );
        reward = RewardMapper.mapToEntity(RewardDTO);
        Reward savedReward = rewardRepository.save(reward);
        return RewardMapper.mapToDTO(savedReward);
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
        Page<Reward> rewards = rewardRepository.findAll(
                PageRequest.of(page, size)
        );
        return rewards.map(RewardMapper::mapToDTO);
    }
}
