package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Event;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.entity.UserEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserEventRepository  extends JpaRepository<UserEvent, UUID> {
    @Query("SELECT e FROM Event e JOIN UserEvent ue ON e.uuid = ue.event.uuid WHERE ue.user.uuid = :userUuid")
    Page<Event> findEventsByUserUuid(@Param("userUuid") UUID userUuid, Pageable pageable);


    @Query("SELECT ue.user FROM UserEvent ue WHERE ue.event.uuid = :eventUuid")
    List<User> findUsersByEventUuid(@Param("eventUuid") UUID eventUuid);

    Optional<UserEvent> findByUserAndEvent(User user, Event event);
}
