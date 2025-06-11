package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.UserEventDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserEventService {
    UserEventDTO createUserEvent(UUID eventUuid, UUID userUuid);
    String deleteUserInTheEvent(UUID eventUuid, UUID userUuid);

    List<UserDTO> getUsersInTheEvent(UUID eventUUID);
    Page<EventDTO> getUserEvents(UUID userUuid, int page);
}
