package com.rewheel.apiservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessDTO {
    private UUID uuid;
    private String name;
    private String email;
    private String category;
    private String location;
    private String phone;
    private String website;
    private Boolean status;

    List<RewardDTO> rewards;

}
