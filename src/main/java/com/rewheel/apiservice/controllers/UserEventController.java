package com.rewheel.apiservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.config.Access;
import java.util.UUID;
import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.dto.UserEventDTO;
import com.rewheel.apiservice.service.UserEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;


import static com.rewheel.apiservice.common.ApiConstant.USER_EVENT_BASE_PATH;

@Tag(name = "Event participation", description = "Join and leave group rides")
@RestController
@RequiredArgsConstructor
@RequestMapping(USER_EVENT_BASE_PATH)
public class UserEventController {

     private final UserEventService userEventService;

     @Operation(summary = "Join an event")
     @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject("{\"event\": {\"uuid\": \"1a12f9ab-891c-403d-97e4-9a3e529ef101\"}}")))
     @PostMapping
     public ResponseEntity<UserEventDTO> createUserEvent(@RequestBody UserEventDTO userEventDTO,
                                                         @AuthenticationPrincipal User user) {
         return ResponseEntity.ok(userEventService.createUserEvent(userEventDTO.getEvent().getUuid(), user.getUuid()));
     }

     @Operation(summary = "Leave an event")
     @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = @ExampleObject("{\"event\": {\"uuid\": \"1a12f9ab-891c-403d-97e4-9a3e529ef101\"}}")))
     @DeleteMapping
     public ResponseEntity<String> deleteUserInTheEvent(@RequestBody UserEventDTO userEventDTO,
                                                        @AuthenticationPrincipal User user) {
         return ResponseEntity.ok(userEventService.deleteUserInTheEvent(userEventDTO.getEvent().getUuid(), user.getUuid()));
     }

     @Operation(summary = "List the events a user has joined, 10 per page")
     @PreAuthorize(Access.SELF_USER)
     @GetMapping("/{userUuid}")
     public ResponseEntity<Page<EventDTO>> getUserEvents(@PathVariable UUID userUuid,
                                                         @RequestParam(defaultValue = "0") int page) {
         return ResponseEntity.ok(userEventService.getUserEvents(userUuid, page));
     }
}
