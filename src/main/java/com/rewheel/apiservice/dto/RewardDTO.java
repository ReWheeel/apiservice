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
public class RewardDTO {
    private String description;
    private Boolean status;
    private Integer points;
    private String image_url;
    private List<TransactionDTO> transactions;
    private BusinessDTO business;
}
