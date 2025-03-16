package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.RouteDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface RouteService {

    //* Methods for users, admin & moderators
    //* CRUD operations for routes
    RouteDTO createRoute(RouteDTO routeDTO);
    RouteDTO getRouteByUUID(UUID uuid);
    RouteDTO updateRoute(RouteDTO routeDTO, UUID uuid);
    String deleteRoute(UUID uuid);

    //* Methods for users
    List<RouteDTO> getAllRoutesForUserSortedByPointsDesc(UUID uuid);
    List<RouteDTO> getAllRoutesForUserSortedByCreatedAt(UUID uuid);
    List<RouteDTO> getAllRoutesForUserSortedByDistance(UUID uuid);
    List<RouteDTO> getAllRoutesForUserSortedByDuration(UUID uuid);
    List<RouteDTO> getAllRoutesForUserSortedByName(UUID uuid);

    //* Methods for admin & moderators
    Page<RouteDTO> getAllRoutes(int page);
    List<RouteDTO> getAllRoutesByUserUUID(UUID uuid);
}
