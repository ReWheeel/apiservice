package com.rewheel.apiservice.dto;

import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.enums.PaymentMethod;
import com.rewheel.apiservice.enums.TypePlan;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuscriptionDTO {
    private UUID uuid;

    @NotNull
    @Enumerated(EnumType.STRING)
    private TypePlan plan;


    @NotNull
    @Enumerated(EnumType.STRING)
    private PaymentMethod payment;

    @NotBlank
    private String name;
    @NotBlank
    private String period;
    private List<String> benefits;
    private String description;
    private String price;
    private Date start_date;
    private Date end_date;

}
