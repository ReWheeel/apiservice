package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.RouteDTO;
import com.rewheel.apiservice.entity.GeoPoint;
import com.rewheel.apiservice.entity.Route;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.RouteMapper;
import com.rewheel.apiservice.repository.GeoPointRepository;
import com.rewheel.apiservice.repository.RouteRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;



import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final UserRepository userRepository;

    @Override
    public RouteDTO createRoute(RouteDTO routeDTO) {
        User user = userRepository.findByUuid(routeDTO.getUser_uuid())
                .orElseThrow(
                        () -> new ResourceNotFound("User not found with UUID: " + routeDTO.getUser_uuid())
                );
        user.setPoints(routeDTO.getPoints());
        userRepository.save(user);
        Route route = RouteMapper.mapToEntity(routeDTO);
        route.setUser(user);
        for (GeoPoint geoPoint : route.getGeoPoints()) {
            geoPoint.setRoute(route);
//            GeoPointRepository geoPointRepository = geoPoint.save();
//            geoPoint.save();
        }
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
        route = RouteMapper.mapUpdateToEntity(route, routeDTO);
        return RouteMapper.mapToRouteDTO(routeRepository.save(route));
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
    public List<RouteDTO> getAllRoutesForUserSortedByPointsDesc(UUID uuid) {
        List<Route> routes = routeRepository.findAllByUserUuidOrderByPointsDesc(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Routes not found")
                );

        return RouteMapper.mapToRouteDTOList(routes);
    }

    @Override
    public List<RouteDTO> getAllRoutesForUserSortedByCreatedAt(UUID uuid) {
        List<Route> routes = routeRepository.findAllByUserUuidOrderByCreatedAtDesc(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Routes not found")
                );
        return RouteMapper.mapToRouteDTOList(routes);
    }

    @Override
    public List<RouteDTO> getAllRoutesForUserSortedByDistance(UUID uuid) {
        List<Route> routes = routeRepository.findAllByUserUuidOrderByDistanceKilometersDesc(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Routes not found")
                );
        return RouteMapper.mapToRouteDTOList(routes);
    }

    @Override
    public List<RouteDTO> getAllRoutesForUserSortedByDuration(UUID uuid) {
        List<Route> routes = routeRepository.findAllByUserUuidOrderByDurationMinutesDesc(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Routes not found")
                );

        return RouteMapper.mapToRouteDTOList(routes);
    }

    @Override
    public List<RouteDTO> getAllRoutesForUserSortedByName(UUID uuid) {
        List<Route> routes = routeRepository.findAllByUserUuidOrderByName(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Route not found with UUID: " + uuid)
                );
    return RouteMapper.mapToRouteDTOList(routes);
    }

    @Override
    public Page<RouteDTO> getAllRoutes(int page) {
        int size = 10;
        Page<Route> routes = routeRepository.findAll(PageRequest.of(page, size));

        return RouteMapper.mapToRouteDTOPage(routes);
    }

    @Override
    public List<RouteDTO> getAllRoutesByUserUUID(UUID uuid) {
        List<Route> routes = routeRepository.findAllByUserUuid(uuid)
                .orElseThrow(
                        () -> new ResourceNotFound("Routes not found")
                );
        return RouteMapper.mapToRouteDTOList(routes);
    }


}
