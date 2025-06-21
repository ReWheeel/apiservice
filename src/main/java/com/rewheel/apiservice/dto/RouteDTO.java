package com.rewheel.apiservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID uuid;
    @Schema(example = "Centro Histórico")
    @NotBlank
    private String name;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Measured from the GPS points")
    private Double distance_kilometers;
    @Schema(example = "12")
    @NotNull
    @PositiveOrZero
    private Double duration_minutes;

    @Schema(description = "In the order they were recorded")
    @NotEmpty
    private List<@Valid GeoPointDTO> geo_points;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "10 per kilometer and 2 per minute, doubled on paid plans")
    private BigInteger points;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID user_uuid;
}
