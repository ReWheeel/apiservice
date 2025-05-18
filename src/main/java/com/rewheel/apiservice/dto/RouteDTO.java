package com.rewheel.apiservice.dto;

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
    private String name;
    private Double distance_kilometers;
    private Double duration_minutes;

//    private String geo_points;
    private List<GeoPointDTO> geo_points;
    private BigInteger points;

    private UUID user_uuid;
}
