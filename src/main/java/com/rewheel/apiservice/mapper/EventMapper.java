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
                .uuid(event.getUuid())
                .name(event.getName())
                .description(event.getDescription())
                .location(event.getLocation())
                .points(event.getPoints())
                .start_date(event.getStartDate())
                .end_date(event.getEndDate())
                .place_name(event.getPlaceName())
                .image_url(event.getImage_url())
                .suscription_uuid(event.getSuscription().getUuid())
                .suscription(SuscriptionMapper.mapToDTO(event.getSuscription()))
                .build();
    }
    public static Event mapToEntity(EventDTO eventDTO){
        return Event.builder()
                .name(eventDTO.getName())
                .description(eventDTO.getDescription())
                .location(eventDTO.getLocation())
                .points(eventDTO.getPoints())
                .startDate(eventDTO.getStart_date())
                .endDate(eventDTO.getEnd_date())
                .placeName(eventDTO.getPlace_name())
                .image_url(eventDTO.getImage_url())
                .build();
    }

    public static Event mapToUpdateEntity(Event event, EventDTO eventDTO) {
        event.setName(eventDTO.getName() != null ? eventDTO.getName() : event.getName());
        event.setDescription(eventDTO.getDescription() != null ? eventDTO.getDescription() : event.getDescription());
        event.setLocation(eventDTO.getLocation() != null ? eventDTO.getLocation() : event.getLocation());
        event.setPoints(eventDTO.getPoints() != null ? eventDTO.getPoints() : event.getPoints());
        event.setStartDate(eventDTO.getStart_date() != null ? eventDTO.getStart_date() : event.getStartDate());
        event.setEndDate(eventDTO.getEnd_date() != null ? eventDTO.getEnd_date() : event.getEndDate());
        return event;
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
