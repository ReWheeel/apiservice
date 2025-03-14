package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.RouteDTO;
import com.rewheel.apiservice.dto.UserDTO;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface RouteService {
    RouteDTO createRoute(RouteDTO routeDTO);
    RouteDTO getRouteByUUID(UUID uuid);
    RouteDTO updateRoute(RouteDTO routeDTO, UUID uuid);
    String deleteRoute(UUID uuid);

    List<RouteDTO> getAllRoutesSortedByPoints(BigDecimal min, BigDecimal max);
    List<RouteDTO> getAllRoutesSortedByCreatedAt(String createdAt);
    List<RouteDTO> getAllRoutesSortedByDistance(String distance);
    List<RouteDTO> getAllRoutesSortedByDuration(String duration);
    List<RouteDTO> getAllRoutesSortedByName(String name);
    Page<RouteDTO> getAllRoutes(int page);
    List<RouteDTO> getAllRoutesByUserUUID(UUID uuid);
}
