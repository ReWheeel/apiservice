package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.exception.ErrorDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.service.EventService;
import com.rewheel.apiservice.service.UserEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.EVENT_BASE_PATH;

@Tag(name = "Events", description = "Group rides")
@RestController
@RequiredArgsConstructor
@RequestMapping(EVENT_BASE_PATH)
public class EventController {
    private final EventService eventService;
    private final UserEventService userEventService;

    @Operation(summary = "Create an event", description = "The place name is looked up from the first coordinate.")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<EventDTO> createEvent(@RequestBody EventDTO eventDTO) {
        EventDTO createdEvent = eventService.createEvent(eventDTO);
        return new ResponseEntity<>(createdEvent, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an event", description = "Fields left out keep their value.")
    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<EventDTO> updateEvent(@RequestBody EventDTO eventDTO, @PathVariable UUID uuid) {
        EventDTO updatedEvent = eventService.updateEvent(eventDTO, uuid);
        return ResponseEntity.ok(updatedEvent);
    }

    @Operation(summary = "Get an event")
    @GetMapping("/{uuid}")
    public ResponseEntity<EventDTO> getEventByUUID(@PathVariable UUID uuid) {
        EventDTO event = eventService.getEventByUUID(uuid);
        return ResponseEntity.ok(event);
    }

    @Operation(summary = "Delete an event")
    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> deleteEvent(@PathVariable UUID uuid) {
        String message = eventService.deleteEvent(uuid);
        return ResponseEntity.ok(message);
    }

    @Operation(summary = "Get an event by its exact name")
    @GetMapping("/name/{name}")
    public ResponseEntity<EventDTO> getEventByName(@PathVariable String name) {
        EventDTO event = eventService.getEventByName(name);
        return ResponseEntity.ok(event);
    }

    @Operation(summary = "List the events with this exact route")
    @GetMapping("/location/{location}")
    public ResponseEntity<List<EventDTO>> getAllEventsByLocation(@PathVariable String location) {
        List<EventDTO> events = eventService.getAllEventsByLocation(location);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "List the events that give this many points")
    @GetMapping("/points-reward/{pointsReward}")
    public ResponseEntity<List<EventDTO>> getAllEventsByPointsReward(@PathVariable BigInteger pointsReward) {
        List<EventDTO> events = eventService.getAllEventsByPointsReward(pointsReward);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "List the events that start on a day (yyyy-MM-dd)")
    @GetMapping("/start-date/{startDate}")
    public ResponseEntity<List<EventDTO>> getAllEventsByStartDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        List<EventDTO> events = eventService.getAllEventsByStartDate(startDate);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "List the events that end on a day (yyyy-MM-dd)")
    @GetMapping("/end-date/{endDate}")
    public ResponseEntity<List<EventDTO>> getAllEventsByEndDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<EventDTO> events = eventService.getAllEventsByEndDate(endDate);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "List the events of a plan")
    @GetMapping("/subscription/{uuid}")
    public ResponseEntity<List<EventDTO>> getEventBySubscriptionUUID(@PathVariable UUID uuid) {
        List<EventDTO> events = eventService.getEventBySuscriptionUUID(uuid);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "Search events by name or description")
    @ApiResponse(responseCode = "200", description = "OK")
    @ApiResponse(responseCode = "404", description = "Nothing matches the search", content = @Content(schema = @Schema(implementation = ErrorDetails.class)))
    @GetMapping("/search")
    public ResponseEntity<List<EventDTO>> searchEvent(@RequestParam String search) {
        List<EventDTO> events = eventService.searchEvent(search);
        return ResponseEntity.ok(events);
    }

    @Operation(summary = "List all events")
    @GetMapping("/all")
    public ResponseEntity<List<EventDTO>> getAllEvents(@RequestParam(defaultValue = "0") int page) {
        List<EventDTO> events = eventService.getAllEvents(page);
        return ResponseEntity.ok(events);
    }
    @Operation(summary = "List the users who joined an event")
    @GetMapping("/{uuid}/participants")
    public ResponseEntity<List<UserDTO>> getUserEventsByEventUUID(@PathVariable UUID uuid) {
        List<UserDTO> users = userEventService.getUsersInTheEvent(uuid);
        return ResponseEntity.ok(users);
    }


}
