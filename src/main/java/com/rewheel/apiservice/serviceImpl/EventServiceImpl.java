package com.rewheel.apiservice.serviceImpl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.entity.Event;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.EventMapper;
import com.rewheel.apiservice.repository.EventRepository;
import com.rewheel.apiservice.repository.SuscriptionRepository;
import com.rewheel.apiservice.service.EventService;
import com.rewheel.apiservice.service.MapService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private  final EventRepository eventRepository;
    private final MapService mapService;
    private final SuscriptionRepository suscriptionRepository;
    @Override
    public EventDTO createEvent(EventDTO eventDTO) {
        Event event = EventMapper.mapToEntity(eventDTO);
        String location = null;
        try {
            location = getDisplayNameForEvent(event.getLocation());
        } catch (Exception e) {
            throw new ResourceNotFound("Error preparing event: " + e.getMessage());
        }

        UUID suscriptionUuid = eventDTO.getSuscription_uuid();
        if (suscriptionUuid == null) {
            throw new ResourceNotFound("Suscription UUID is null");
        }

        Suscription suscription = suscriptionRepository.findByUuid(suscriptionUuid)
                .orElseThrow(() -> new ResourceNotFound("Suscription not found with UUID: " + suscriptionUuid));

        event.setSuscription(suscription);
        event.setPlaceName(location);
        Event savedEvent = eventRepository.save(event);
        return EventMapper.mapToDTO(savedEvent);
    }


    @Override
    public EventDTO updateEvent(EventDTO eventDTO, UUID uuid) {
        Event event = eventRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Event not found with UUID: " + uuid)
        );
        event = EventMapper.mapToUpdateEntity(event, eventDTO);
        return  EventMapper.mapToDTO(eventRepository.save(event));
    }

    @Override
    public EventDTO getEventByUUID(UUID uuid) {
        Event event = eventRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Event not found with UUID: " + uuid)
        );
        return EventMapper.mapToDTO(event);
    }

    @Override
    public String deleteEvent(UUID uuid) {
        Event event = eventRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Event not found with UUID: " + uuid)
        );
        eventRepository.delete(event);
        return "The event with UUID: " + uuid + "event: " + event+" has been deleted";
    }

    @Override
    public EventDTO getEventByName(String name) {
        Event event = eventRepository.findByName(name).orElseThrow(
                () -> new ResourceNotFound("Event not found with name: " + name)
        );
        return EventMapper.mapToDTO(event);
    }

    @Override
    public List<EventDTO> getAllEventsByLocation(String location) {
        List<Event> event = eventRepository.findByLocation(location).orElseThrow(
                () -> new ResourceNotFound("Event not found with location: " + location)
        );
        return EventMapper.mapToDTOList(event);
    }

    @Override
    public List<EventDTO> getAllEventsByPointsReward(BigInteger points_reward) {
        List<Event> event = eventRepository.findAllByPoints(points_reward).orElseThrow(
                () -> new ResourceNotFound("Event not found with points_reward: " + points_reward)
        );
        return  EventMapper.mapToDTOList(event);
    }

    @Override
    public List<EventDTO> getAllEventsByStartDate(Date start_date) {
        List<Event> event = eventRepository.findAllByStartDate(start_date).orElseThrow(
                () -> new ResourceNotFound("Event not found with start_date: " + start_date)
        );
        return  EventMapper.mapToDTOList(event);
    }

    @Override
    public List<EventDTO> getAllEventsByEndDate(Date end_date) {
        List <Event> event = eventRepository.findAllByEndDate(end_date).orElseThrow(
                () -> new ResourceNotFound("Event not found with end_date: " + end_date)
        );
        return  EventMapper.mapToDTOList(event);
    }

    @Override
    public List<EventDTO> getEventBySuscriptionUUID(UUID uuid) {
        List<Event> event = eventRepository.findBySuscription_uuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Event not found with suscription_uuid: " + uuid)
        );
        return  EventMapper.mapToDTOList(event);
    }

    @Override
    public List<EventDTO> searchEvent(String search) {

        List<Event> event = eventRepository.search(search);
        if(event.isEmpty())
            throw new ResourceNotFound("Event not found with search: " + search);
        return  EventMapper.mapToDTOList(event);
    }

    @Override
    public List<EventDTO> getAllEvents(int page) {
        int size = 10;
        List<Event> eventsPage = eventRepository.findAllListEvents();
        return  EventMapper.mapToDTOList(eventsPage);
//        return eventsPage.getContent().stream().map(EventMapper::mapToDTO).toList();
    }

    public String getDisplayNameForEvent(String locationJson) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        List<Map<String, Double>> coordinates = objectMapper.readValue(
                locationJson, new TypeReference<List<Map<String, Double>>>() {}
        );
        double latitude = coordinates.get(0).get("lat");
        double longitude = coordinates.get(0).get("lng");

        return mapService.getLocationName(latitude, longitude);
    }



}
