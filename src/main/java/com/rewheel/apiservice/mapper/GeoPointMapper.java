package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.GeoPointDTO;
import com.rewheel.apiservice.entity.GeoPoint;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)

public class GeoPointMapper {

    public static GeoPointDTO mapToGeoPointDTO(GeoPoint geoPoint) {
        return  GeoPointDTO.builder()
                .uuid(geoPoint.getUuid())
                .route_uuid(geoPoint.getRoute().getUuid())
                .latitude(geoPoint.getLatitude())
                .longitude(geoPoint.getLongitude())
                .build();
    }
    public static GeoPoint mapToEntity(GeoPointDTO geoPointDTO) {
        return GeoPoint.builder()
                .uuid(geoPointDTO.getUuid())
                .latitude(geoPointDTO.getLatitude())
                .longitude(geoPointDTO.getLongitude())
                .build();
    }
    public static GeoPoint mapUpdateToEntity(GeoPoint geoPoint, GeoPointDTO geoPointDTO) {
        geoPoint.setLatitude(geoPointDTO.getLatitude() != null ? geoPointDTO.getLatitude() : geoPoint.getLatitude());
        geoPoint.setLongitude(geoPointDTO.getLongitude() != null ? geoPointDTO.getLongitude() : geoPoint.getLongitude());
        return geoPoint;
    }
    public static List<GeoPointDTO> mapToListGeoPointDTO(List<GeoPoint> geoPoints) {
        return geoPoints.stream()
                .map(GeoPointMapper::mapToGeoPointDTO)
                .collect(java.util.stream.Collectors.toList());
    }
    public static List<GeoPoint> mapToEntityList(List<GeoPointDTO> geoPointDTOs) {
        return geoPointDTOs.stream()
                .map(GeoPointMapper::mapToEntity)
                .collect(java.util.stream.Collectors.toList());
    }
}
