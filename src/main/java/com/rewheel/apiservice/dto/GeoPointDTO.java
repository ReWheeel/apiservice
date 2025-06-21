package com.rewheel.apiservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeoPointDTO {
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID  uuid;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private UUID route_uuid;
    @Schema(example = "19.7025")
    @NotNull
    @Min(-90)
    @Max(90)
    private Double latitude;
    @Schema(example = "-101.1948")
    @NotNull
    @Min(-180)
    @Max(180)
    private Double longitude;
}
