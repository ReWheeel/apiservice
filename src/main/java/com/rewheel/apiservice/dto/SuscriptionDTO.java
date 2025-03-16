package com.rewheel.apiservice.dto;

import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class SuscriptionDTO {
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    private TypePlan plan;

    @Enumerated(EnumType.STRING)
    private PaymentMethod payment;

    private String description;
    private String price;
    private String start_date;
    private String end_date;


}
