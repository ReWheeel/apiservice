package com.rewheel.apiservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Routes", description = "Rides with their GPS points")
@RestController
@RequiredArgsConstructor
@RequestMapping(ROUTE_BASE_PATH)
public class RouteController {
    private final RouteService routeService;

    @Operation(summary = "Save a ride", description = "The server calculates its distance and points.")
    @PostMapping("/user/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<RouteDTO> createRoute(@Valid @RequestBody RouteDTO routeDTO, @PathVariable UUID uuid) {
        routeDTO.setUser_uuid(uuid);
        return ResponseEntity.ok(routeService.createRoute(routeDTO));
    }

    @Operation(summary = "Get a ride with its GPS points")
    @GetMapping("/{uuid}")
    @PreAuthorize(Access.ROUTE_OWNER)
    public ResponseEntity<RouteDTO> getRouteByUUID(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getRouteByUUID(uuid));
    }

    @Operation(summary = "Update a ride")
    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ROUTE_OWNER)
    public ResponseEntity<RouteDTO> updateRoute(@RequestBody RouteDTO routeDTO, @PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.updateRoute(routeDTO, uuid));
    }

    @Operation(summary = "Delete a ride")
    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ROUTE_OWNER)
    public ResponseEntity<String> deleteRoute(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.deleteRoute(uuid));
    }

    @Operation(summary = "List every ride, 10 per page")
    @GetMapping("/all")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<RouteDTO>> getAllRoutes(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(routeService.getAllRoutes(page));
    }

    @Operation(summary = "List the rides of a user")
    @GetMapping("/user/{uuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getAllRoutesByUserUUID(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesByUserUUID(uuid));
    }

    @Operation(summary = "List the rides of a user by points")
    @GetMapping("/user/{uuid}/points")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByPoints(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByPointsDesc(uuid));
    }

    @Operation(summary = "List the rides of a user by date")
    @GetMapping("/user/{uuid}/createdAt")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByCreatedAt(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByCreatedAt(uuid));
    }

    @Operation(summary = "List the rides of a user by distance")
    @GetMapping("/user/{uuid}/distance")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByDistance(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByDistance(uuid));
    }

    @Operation(summary = "List the rides of a user by duration")
    @GetMapping("/user/{uuid}/duration")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByDuration(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByDuration(uuid));
    }

    @Operation(summary = "List the rides of a user by name")
    @GetMapping("/user/{uuid}/name")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<List<RouteDTO>> getRoutesSortedByName(@PathVariable UUID uuid) {
        return ResponseEntity.ok(routeService.getAllRoutesForUserSortedByName(uuid));
    }

}
