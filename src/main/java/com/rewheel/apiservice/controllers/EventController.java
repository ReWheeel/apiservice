package com.rewheel.apiservice.controllers;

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

@RestController
@RequiredArgsConstructor
@RequestMapping(EVENT_BASE_PATH)
public class EventController {
    private final EventService eventService;
    private final UserEventService userEventService;

    @PostMapping
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<EventDTO> createEvent(@RequestBody EventDTO eventDTO) {
        EventDTO createdEvent = eventService.createEvent(eventDTO);
        return new ResponseEntity<>(createdEvent, HttpStatus.CREATED);
    }

    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<EventDTO> updateEvent(@RequestBody EventDTO eventDTO, @PathVariable UUID uuid) {
        EventDTO updatedEvent = eventService.updateEvent(eventDTO, uuid);
        return ResponseEntity.ok(updatedEvent);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<EventDTO> getEventByUUID(@PathVariable UUID uuid) {
        EventDTO event = eventService.getEventByUUID(uuid);
        return ResponseEntity.ok(event);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> deleteEvent(@PathVariable UUID uuid) {
        String message = eventService.deleteEvent(uuid);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<EventDTO> getEventByName(@PathVariable String name) {
        EventDTO event = eventService.getEventByName(name);
        return ResponseEntity.ok(event);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<EventDTO>> getAllEventsByLocation(@PathVariable String location) {
        List<EventDTO> events = eventService.getAllEventsByLocation(location);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/points-reward/{pointsReward}")
    public ResponseEntity<List<EventDTO>> getAllEventsByPointsReward(@PathVariable BigInteger pointsReward) {
        List<EventDTO> events = eventService.getAllEventsByPointsReward(pointsReward);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/start-date/{startDate}")
    public ResponseEntity<List<EventDTO>> getAllEventsByStartDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate) {
        List<EventDTO> events = eventService.getAllEventsByStartDate(startDate);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/end-date/{endDate}")
    public ResponseEntity<List<EventDTO>> getAllEventsByEndDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<EventDTO> events = eventService.getAllEventsByEndDate(endDate);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/subscription/{uuid}")
    public ResponseEntity<List<EventDTO>> getEventBySubscriptionUUID(@PathVariable UUID uuid) {
        List<EventDTO> events = eventService.getEventBySuscriptionUUID(uuid);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EventDTO>> searchEvent(@RequestParam String search) {
        List<EventDTO> events = eventService.searchEvent(search);
        return ResponseEntity.ok(events);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EventDTO>> getAllEvents(@RequestParam(defaultValue = "0") int page) {
        List<EventDTO> events = eventService.getAllEvents(page);
        return ResponseEntity.ok(events);
    }
    @GetMapping("/{uuid}/participants")
    public ResponseEntity<List<UserDTO>> getUserEventsByEventUUID(@PathVariable UUID uuid) {
        List<UserDTO> users = userEventService.getUsersInTheEvent(uuid);
        return ResponseEntity.ok(users);
    }


}
