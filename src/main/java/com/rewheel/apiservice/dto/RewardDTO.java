package com.rewheel.apiservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RewardDTO {
    private UUID uuid;
    private String title;
    private String description;
    private Boolean status;
    private BigInteger points;
    private String image_url;

    private UUID business_uuid;
    private BusinessDTO business;
}
