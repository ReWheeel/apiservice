package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.RouteDTO;
import com.rewheel.apiservice.entity.Route;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;


import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RouteMapper {
    public static RouteDTO mapToRouteDTO(Route route) {
        return  RouteDTO.builder()
                .distance_kilometers(route.getDistance_kilometers())
                .duration_minutes(route.getDuration_minutes())
                .start_point(route.getStart_point())
                .end_point(route.getEnd_point())
                .points(route.getPoints())
                .name(route.getName())
                .user_uuid(route.getUser().getUuid())
                .build();
    }
    public static Route mapToEntity(RouteDTO routeDTO) {
        return Route.builder()
                .distance_kilometers(routeDTO.getDistance_kilometers())
                .duration_minutes(routeDTO.getDuration_minutes())
                .start_point(routeDTO.getStart_point())
                .end_point(routeDTO.getEnd_point())
                .points(routeDTO.getPoints())
                .name(routeDTO.getName())
                .build();
    }
    public static List<RouteDTO> mapToRouteDTOList(List<Route> routes) {
        return routes.stream()
                .map(RouteMapper::mapToRouteDTO)
                .collect(java.util.stream.Collectors.toList());
    }
    public static List<Route> mapToEntityList(List<RouteDTO> routeDTOs) {
        return routeDTOs.stream()
                .map(RouteMapper::mapToEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    public static Page<RouteDTO> mapToRouteDTOPage(Page<Route> routes) {
        return routes.map(RouteMapper::mapToRouteDTO);
    }


}
