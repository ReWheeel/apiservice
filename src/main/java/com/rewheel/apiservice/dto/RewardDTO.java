package com.rewheel.apiservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID uuid;
    private String title;
    private String description;
    private Boolean status;
    @Schema(description = "Price in points", example = "500")
    private BigInteger points;
    private String image_url;

    @Schema(description = "Required to create a coupon")
    private UUID business_uuid;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private BusinessDTO business;
}
