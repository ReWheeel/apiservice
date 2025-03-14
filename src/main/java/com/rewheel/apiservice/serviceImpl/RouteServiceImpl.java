package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.RouteDTO;
import com.rewheel.apiservice.entity.Route;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.RouteMapper;
import com.rewheel.apiservice.repository.RouteRepository;
import com.rewheel.apiservice.service.RouteService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    @Override
    public RouteDTO createRoute(RouteDTO routeDTO) {
        Route route = RouteMapper.mapToEntity(routeDTO);
        Route savedRoute = routeRepository.save(route);
        return RouteMapper.mapToRouteDTO(route);
    }

    @Override
    public RouteDTO getRouteByUUID(UUID uuid) {
        Route route = routeRepository.findByUuid(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Route not found with UUID: " + uuid)
                );
        return RouteMapper.mapToRouteDTO(route);
    }

    @Override
    public RouteDTO updateRoute(RouteDTO routeDTO, UUID uuid) {
        Route route = routeRepository.findByUuid(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Route not found with UUID: " + uuid)
                );
        route = RouteMapper.mapToEntity(routeDTO);
        return null;
    }

    @Override
    public String deleteRoute(UUID uuid) {
        Route route = routeRepository.findByUuid(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Route not found with UUID: " + uuid)
                );
        routeRepository.delete(route);
        return "Successfully deleted route with UUID: " + uuid;
    }

    @Override
    public List<RouteDTO> getAllRoutesSortedByPoints {
        Route route = routeRepository.findAllByOrderByPointsDesc()
                .orElseThrow(
                        () -> new ResourceNotFound("Route not found with points: " + min + " - " + max)
                );

        return List.of();
    }

    @Override
    public List<RouteDTO> getAllRoutesSortedByCreatedAt(String createdAt) {
        return List.of();
    }

    @Override
    public List<RouteDTO> getAllRoutesSortedByDistance(String distance) {
        return List.of();
    }

    @Override
    public List<RouteDTO> getAllRoutesSortedByDuration(String duration) {
        return List.of();
    }

    @Override
    public List<RouteDTO> getAllRoutesSortedByName(String name) {
        List<Route> routes = routeRepository.findByName(name)
                .orElseThrow(
                        () -> new ResourceNotFound("Route not found with name: " + name)
                );
    return RouteMapper.mapToRouteDTOList(routes);
    }

    @Override
    public Page<RouteDTO> getAllRoutes(int page) {
        int size = 10;
        Page<Route> routes = routeRepository.findAll(PageRequest.of(page, size));
        if(routes.isEmpty()) {
            throw new ResourceNotFound("No routes found");
        }
      return routes.map(RouteMapper::mapToRouteDTO);
    }

    @Override
    public List<RouteDTO> getAllRoutesByUserUUID(UUID uuid) {
        return List.of();
    }


}
