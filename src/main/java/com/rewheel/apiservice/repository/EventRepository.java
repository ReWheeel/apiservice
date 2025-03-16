package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Event;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EventRepository extends JpaRepository<Event, UUID> {
    Optional<Event> findByUuid(UUID uuid);
    Optional<Event> findByName(String name);

    Optional<List<Event>> findByLocation(String location);
    Optional<List<Event>> findByPoints_reward(BigInteger points_reward);
    Optional<List<Event>> findByStart_date(Date start_date);
    Optional<List<Event>> findByEnd_date(Date end_date);

    Optional<List<Event>> findBySuscription_uuid(UUID suscription_uuid);
   @Query("""
            SELECT e FROM Event e
                    where(
                        :keyword IS NULL OR :keyword= ''
                        OR LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
                        OR LOWER(e.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
                        OR LOWER(e.location) LIKE LOWER(CONCAT('%', :keyword, '%'))
                        OR LOWER(e.points_reward) LIKE LOWER(CONCAT('%', :keyword, '%'))
                    )
                    
        """)
    Optional<List<Event>> search(@Param("keyword") String keyword);
}
