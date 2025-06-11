package com.rewheel.apiservice.serviceImpl;

import org.springframework.transaction.annotation.Transactional;
import com.rewheel.apiservice.utils.PointsCalculator;
import com.rewheel.apiservice.enums.TypePlan;
import java.math.BigInteger;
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
    @Transactional
    public RouteDTO createRoute(RouteDTO routeDTO) {
        User user = userRepository.findByUuid(routeDTO.getUser_uuid())
                .orElseThrow(
                        () -> new ResourceNotFound("User not found with UUID: " + routeDTO.getUser_uuid())
                );
        double distance = PointsCalculator.distanceKm(routeDTO.getGeo_points());
        TypePlan plan = user.getSuscription() != null ? user.getSuscription().getPlan() : TypePlan.BASIC;
        BigInteger points = PointsCalculator.pointsFor(distance, routeDTO.getDuration_minutes(), plan);

        Route route = RouteMapper.mapToEntity(routeDTO);
        route.setUser(user);
        route.setDistanceKilometers(distance);
        route.setPoints(points);
        for (int i = 0; i < route.getGeoPoints().size(); i++) {
            GeoPoint geoPoint = route.getGeoPoints().get(i);
            geoPoint.setRoute(route);
            geoPoint.setPosition(i);
        }
        RouteDTO savedRoute = RouteMapper.mapToRouteDTO(routeRepository.save(route));
        userRepository.addPoints(user.getUuid(), points);
        return savedRoute;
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
        // Only the name can change, the rest is a record of the ride
        if (routeDTO.getName() != null && !routeDTO.getName().isBlank()) {
            route.setName(routeDTO.getName());
        }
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
