package com.rewheel.apiservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessDTO {
    private String name;
    private String email;
    private String category;
    private String location;
    private String phone;
    private String website;
    private Boolean status;
    private List<RewardDTO> rewards;

}
