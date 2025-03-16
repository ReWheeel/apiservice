package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.entity.Event;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EventMapper {
    public  static EventDTO mapToDTO(Event event){
        return EventDTO.builder()
                .name(event.getName())
                .description(event.getDescription())
                .location(event.getLocation())
                .points_reward(event.getPoints_reward())
                .start_date(event.getStart_date())
                .end_date(event.getEnd_date())
                .image_url(event.getImage_url())
                .suscription_uuid(event.getSuscription().getUuid())
                .build();
    }
    public static Event mapToEntity(EventDTO eventDTO){
        return Event.builder()
                .name(eventDTO.getName())
                .description(eventDTO.getDescription())
                .location(eventDTO.getLocation())
                .points_reward(eventDTO.getPoints_reward())
                .start_date(eventDTO.getStart_date())
                .end_date(eventDTO.getEnd_date())
                .image_url(eventDTO.getImage_url())
                .build();
    }

    public static List<EventDTO> mapToDTOList(List<Event> events) {
        return events.stream()
                .map(EventMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static List<Event> mapToEntityList(List<EventDTO> eventDTOs) {
        return eventDTOs.stream()
                .map(EventMapper::mapToEntity)
                .collect(Collectors.toList());
    }
}
