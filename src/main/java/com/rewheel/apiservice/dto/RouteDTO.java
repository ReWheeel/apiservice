package com.rewheel.apiservice.dto;

import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouteDTO {
    private UUID uuid;
    @NotBlank
    private String name;
    private Double distance_kilometers;
    @NotNull
    @PositiveOrZero
    private Double duration_minutes;

    @NotEmpty
    private List<@Valid GeoPointDTO> geo_points;
    private BigInteger points;

    private UUID user_uuid;
}
