package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.RewardDTO;
import com.rewheel.apiservice.entity.Reward;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.MODULE.PRIVATE)
public class RewardMapper {
    public static RewardDTO mapToDTO(Reward reward) {
        return RewardDTO.builder()
                .uuid(reward.getUuid())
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
                .description(rewardDTO.getDescription())
                .status(rewardDTO.getStatus())
                .points(BigInteger.valueOf(rewardDTO.getPoints().intValue()))
                .image_url(rewardDTO.getImage_url())

                .build();
    }

    public static List<RewardDTO> mapToDTOList(List<Reward> rewards) {
        return rewards.stream()
                .map(RewardMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static List<Reward> mapToEntityList(List<RewardDTO> rewardDTOs) {
        return rewardDTOs.stream()
                .map(RewardMapper::mapToEntity)
                .collect(Collectors.toList());
    }
}
