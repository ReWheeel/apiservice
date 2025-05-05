package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Event;
import com.rewheel.apiservice.entity.UserEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserEventRepository  extends JpaRepository<UserEvent, UUID> {
    @Query("SELECT e FROM Event e JOIN UserEvent ue ON e.uuid = ue.event.uuid WHERE ue.user.uuid = :userUuid")
    Page<Event> findEventsByUserUuid(@Param("userUuid") UUID userUuid, Pageable pageable);
}
