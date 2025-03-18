package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.dto.RouteDTO;
import com.rewheel.apiservice.service.RouteService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.ROUTE_BASE_PATH;
@RestController
@RequiredArgsConstructor
@RequestMapping(ROUTE_BASE_PATH)
public class RouteController {
    private final RouteService routeService;

    @PostMapping("/user/{uuid}")
    public ResponseEntity<RouteDTO> createRoute(@RequestBody RouteDTO routeDTO, @PathVariable UUID uuid) {
        routeDTO.setUser_uuid(uuid);
        return ResponseEntity.ok(routeService.createRoute(routeDTO));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<RouteDTO> getRouteByUUID(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getRouteByUUID(uuid));
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<RouteDTO> updateRoute(@RequestBody RouteDTO routeDTO, @PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.updateRoute(routeDTO, uuid));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<String> deleteRoute(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.deleteRoute(uuid));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<RouteDTO>> getAllRoutes(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(routeService.getAllRoutes(page));
    }

    @GetMapping("/user/{uuid}")
    public ResponseEntity<List<RouteDTO>> getAllRoutesByUserUUID(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesByUserUUID(uuid));
    }

    @GetMapping("/user/{uuid}/points")
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByPoints(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByPointsDesc(uuid));
    }

    @GetMapping("/user/{uuid}/createdAt")
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByCreatedAt(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByCreatedAt(uuid));
    }

    @GetMapping("/user/{uuid}/distance")
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByDistance(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByDistance(uuid));
    }

    @GetMapping("/user/{uuid}/duration")
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByDuration(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByDuration(uuid));
    }

    @GetMapping("/user/{uuid}/name")
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByName(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByName(uuid));
    }

}
