package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.dto.UserEventDTO;
import com.rewheel.apiservice.service.UserEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;


import static com.rewheel.apiservice.common.ApiConstant.USER_EVENT_BASE_PATH;

@RestController
@RequiredArgsConstructor
@RequestMapping(USER_EVENT_BASE_PATH)
public class UserEventController {

     private final UserEventService userEventService;

     @PostMapping
     public ResponseEntity<UserEventDTO> createUserEvent(@RequestBody UserEventDTO userEventDTO) {
         return ResponseEntity.ok(userEventService.createUserEvent(userEventDTO));
     }

     @DeleteMapping
     public ResponseEntity<String> deleteUserInTheEvent(@RequestBody UserEventDTO userEventDTO) {
         return ResponseEntity.ok(userEventService.deleteUserInTheEvent(userEventDTO));
     }

     @GetMapping("/{userUuid}")
     public ResponseEntity<Page<EventDTO>> getUserEvents(@RequestBody  UserEventDTO userEventDTO,
                                                         @RequestParam(defaultValue = "0") int page,
                                                         @RequestHeader("Authorization") String token) {
         return ResponseEntity.ok(userEventService.getUserEvents(userEventDTO, page, token));
     }
}
