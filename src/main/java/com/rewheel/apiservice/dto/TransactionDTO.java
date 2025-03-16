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
public class TransactionDTO {
    private UUID uuid;
    private String description;
    private BigInteger points;
    private UUID user_uuid;
    private UUID transaction_uuid;
}
