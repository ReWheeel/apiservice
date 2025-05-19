package com.rewheel.apiservice.dto;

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
    private UUID  uuid;
    private UUID route_uuid;
    private Double latitude;
    private Double longitude;
}
