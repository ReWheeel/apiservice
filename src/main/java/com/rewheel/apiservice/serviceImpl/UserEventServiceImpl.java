package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.EventDTO;
import com.rewheel.apiservice.dto.UserDTO;
import com.rewheel.apiservice.dto.UserEventDTO;
import com.rewheel.apiservice.entity.Event;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.entity.UserEvent;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.EventMapper;
import com.rewheel.apiservice.mapper.UserEventMapper;
import com.rewheel.apiservice.mapper.UserMapper;
import com.rewheel.apiservice.repository.EventRepository;
import com.rewheel.apiservice.repository.UserEventRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.JwtService;
import com.rewheel.apiservice.service.UserEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor

public class UserEventServiceImpl implements UserEventService {
    private final UserEventRepository userEventRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final JwtService jwtService;


    @Override
    public UserEventDTO createUserEvent(UserEventDTO userEventDTO) {
        UUID userUuid = userEventDTO.getUser().getUuid();
        UUID eventUuid = userEventDTO.getEvent().getUuid();

        User user = userRepository.findByUuid(userUuid)
                .orElseThrow(() -> new ResourceNotFound("User not found"));

        Event event = eventRepository.findByUuid(eventUuid)
                .orElseThrow(() -> new ResourceNotFound("Event not found"));

        UserEvent userEvent = new UserEvent();
        userEvent.setUser(user);
        userEvent.setEvent(event);
        userEvent = userEventRepository.save(userEvent);
        return UserEventMapper.mapToDTO(userEvent);
    }

    @Override
    public String deleteUserInTheEvent(UserEventDTO userEventDTO) {
        UUID userUuid = userEventDTO.getUser().getUuid();
        UUID eventUuid = userEventDTO.getEvent().getUuid();

        User user = userRepository.findByUuid(userUuid)
                .orElseThrow(() -> new ResourceNotFound("User not found"));

        Event event = eventRepository.findByUuid(eventUuid)
                .orElseThrow(() -> new ResourceNotFound("Event not found"));

        UserEvent userEvent = userEventRepository.findByUserAndEvent(user, event)
                .orElseThrow(() -> new ResourceNotFound("UserEvent not found"));

        userEventRepository.delete(userEvent);
        return "UserEvent deleted successfully";
    }


    @Override
    public List<UserDTO> getUsersInTheEvent(UUID eventUUID) {
        List<User> users = userEventRepository.findUsersByEventUuid(eventUUID);
        return UserMapper.maptoDTOListOnlyUser(users);
    }

    @Override
    public Page<EventDTO> getUserEvents(UserEventDTO userEventDTO, int page, String token) {
        UUID userUUID =  userEventDTO.getUser().getUuid();
        if(userUUID == null) {
            userUUID = UUID.fromString(jwtService.extractUsername(token.substring(7)));
        }
        final UUID finalUserUUID = userUUID;
        int size = 10;
        userRepository.findByUuid(userUUID).orElseThrow(
                () -> new ResourceNotFound("User not found with UUID: " + finalUserUUID)
        );
        Page<Event> events = userEventRepository.findEventsByUserUuid(userUUID, PageRequest.of(page, size));
        return events.map(EventMapper::mapToDTO);
    }
}
