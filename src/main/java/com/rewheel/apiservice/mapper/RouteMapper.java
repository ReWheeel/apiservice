package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.RouteDTO;
import com.rewheel.apiservice.entity.Route;
import com.rewheel.apiservice.repository.UserRepository;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;


import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RouteMapper {

    public static RouteDTO mapToRouteDTO(Route route) {
        return  RouteDTO.builder()
                .uuid(route.getUuid())
                .distance_kilometers(route.getDistanceKilometers())
                .duration_minutes(route.getDurationMinutes())
                .start_point(route.getStart_point())
                .end_point(route.getEnd_point())
                .points(route.getPoints())
                .name(route.getName())
                .user_uuid(route.getUser().getUuid())
                .build();
    }
    public static Route mapToEntity(RouteDTO routeDTO) {
        return Route.builder()
                .distanceKilometers(routeDTO.getDistance_kilometers())
                .durationMinutes(routeDTO.getDuration_minutes())
                .start_point(routeDTO.getStart_point())
                .end_point(routeDTO.getEnd_point())
                .points(routeDTO.getPoints())
                .name(routeDTO.getName())
                .build();
    }
    public static Route mapUpdateToEntity(Route route, RouteDTO routeDTO) {
        route.setDistanceKilometers(routeDTO.getDistance_kilometers() != null ? routeDTO.getDistance_kilometers() : route.getDistanceKilometers());
        route.setDurationMinutes(routeDTO.getDuration_minutes() != null ? routeDTO.getDuration_minutes() : route.getDurationMinutes());
        route.setStart_point(routeDTO.getStart_point() != null ? routeDTO.getStart_point() : route.getStart_point());
        route.setEnd_point(routeDTO.getEnd_point() != null ? routeDTO.getEnd_point() : route.getEnd_point());
        route.setPoints(routeDTO.getPoints() != null ? routeDTO.getPoints() : route.getPoints());
        route.setName(routeDTO.getName() != null ? routeDTO.getName() : route.getName());
        return route;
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
