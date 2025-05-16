package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.RewardDTO;
import com.rewheel.apiservice.entity.Reward;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RewardMapper {
    public static RewardDTO mapToDTO(Reward reward) {
        RewardDTO rewardDTO = mapToDTOWithoutBusiness(reward);
        rewardDTO.setBusiness(BusinessMapper.mapToDTOWithoutRewards(reward.getBusiness()));
        return rewardDTO;
    }


    public static RewardDTO mapToDTOWithoutBusiness(Reward reward) {
        return RewardDTO.builder()
                .uuid(reward.getUuid())
                .title(reward.getTitle())
                .description(reward.getDescription())
                .status(reward.getStatus())
                .points(BigInteger.valueOf(reward.getPoints().intValue()))
                .image_url(reward.getImage_url())
                .business_uuid(reward.getBusiness().getUuid())
                .build();
    }

    public static Reward mapToEntity(RewardDTO rewardDTO) {
        return Reward.builder()
                .uuid(rewardDTO.getUuid())
                .title(rewardDTO.getTitle())
                .description(rewardDTO.getDescription())
                .status(rewardDTO.getStatus())
                .points(BigInteger.valueOf(rewardDTO.getPoints().intValue()))
                .image_url(rewardDTO.getImage_url())
                .build();
    }
    public static Reward mapToUpdateEntity(Reward reward, RewardDTO rewardDTO) {
        reward.setTitle(rewardDTO.getTitle() != null ? rewardDTO.getTitle() : reward.getTitle());
        reward.setPoints(rewardDTO.getPoints() != null ? BigInteger.valueOf(rewardDTO.getPoints().intValue()) : reward.getPoints());
        reward.setDescription(rewardDTO.getDescription() != null ? rewardDTO.getDescription() : reward.getDescription());
        reward.setStatus(rewardDTO.getStatus() != null ? rewardDTO.getStatus() : reward.getStatus());
        reward.setImage_url(rewardDTO.getImage_url() != null ? rewardDTO.getImage_url() : reward.getImage_url());
        return reward;
    }

    public static List<RewardDTO> mapToDTOList(List<Reward> rewards) {
        return rewards.stream()
                .map(RewardMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static  List<RewardDTO> mapToDTOListWithoutBusiness(List<Reward> rewards) {
        return rewards.stream()
                .map(RewardMapper::mapToDTOWithoutBusiness)
                .collect(Collectors.toList());
    }
    public static List<Reward> mapToEntityList(List<RewardDTO> rewardDTOs) {
        return rewardDTOs.stream()
                .map(RewardMapper::mapToEntity)
                .collect(Collectors.toList());
    }
}
