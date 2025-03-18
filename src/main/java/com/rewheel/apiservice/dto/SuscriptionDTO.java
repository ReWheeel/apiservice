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

import java.time.LocalDate;
import java.util.Date;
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
    private Date start_date;
    private Date end_date;

}
