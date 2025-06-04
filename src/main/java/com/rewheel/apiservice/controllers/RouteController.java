package com.rewheel.apiservice.controllers;

import jakarta.validation.Valid;
import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize(Access.SELF)
    public ResponseEntity<RouteDTO> createRoute(@Valid @RequestBody RouteDTO routeDTO, @PathVariable UUID uuid) {
        routeDTO.setUser_uuid(uuid);
        return ResponseEntity.ok(routeService.createRoute(routeDTO));
    }

    @GetMapping("/{uuid}")
    @PreAuthorize(Access.ROUTE_OWNER)
    public ResponseEntity<RouteDTO> getRouteByUUID(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getRouteByUUID(uuid));
    }

    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ROUTE_OWNER)
    public ResponseEntity<RouteDTO> updateRoute(@RequestBody RouteDTO routeDTO, @PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.updateRoute(routeDTO, uuid));
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ROUTE_OWNER)
    public ResponseEntity<String> deleteRoute(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.deleteRoute(uuid));
    }

    @GetMapping("/all")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<RouteDTO>> getAllRoutes(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(routeService.getAllRoutes(page));
    }

    @GetMapping("/user/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getAllRoutesByUserUUID(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesByUserUUID(uuid));
    }

    @GetMapping("/user/{uuid}/points")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByPoints(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByPointsDesc(uuid));
    }

    @GetMapping("/user/{uuid}/createdAt")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByCreatedAt(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByCreatedAt(uuid));
    }

    @GetMapping("/user/{uuid}/distance")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByDistance(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByDistance(uuid));
    }

    @GetMapping("/user/{uuid}/duration")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByDuration(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByDuration(uuid));
    }

    @GetMapping("/user/{uuid}/name")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByName(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByName(uuid));
    }

}
