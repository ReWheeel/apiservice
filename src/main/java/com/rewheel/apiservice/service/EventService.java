package com.rewheel.apiservice.service;


import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.dto.UserDTO;
import org.springframework.data.domain.Page;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface EventService {
    EventDTO createEvent(EventDTO event);
    EventDTO updateEvent(EventDTO eventDTO, UUID uuid);
    EventDTO getEventByUUID(UUID uuid);
    String deleteEvent(UUID uuid);

    EventDTO getEventByName(String name);
    List<EventDTO> getAllEventsByLocation(String location);
    List<EventDTO> getAllEventsByPointsReward(BigInteger points_reward);
    List<EventDTO> getAllEventsByStartDate(LocalDate startDate);
    List<EventDTO> getAllEventsByEndDate(LocalDate endDate);
    List<EventDTO> getEventBySuscriptionUUID(UUID uuid);

    List<EventDTO> searchEvent(String search);
    List<EventDTO> getAllEvents(int page);
}
