package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EventRepository extends JpaRepository<Event, UUID> {
    Optional<Event> findByUuid(UUID uuid);
    Optional<Event> findByName(String name);

    Optional<List<Event>> findByLocation(String location);
    Optional<List<Event>> findAllByPoints(BigInteger points_reward);

    @Query("SELECT e FROM Event e WHERE CAST(e.startDate AS LocalDate) = :date")
    List<Event> findAllByStartDate(@Param("date") LocalDate date);

    @Query("SELECT e FROM Event e WHERE CAST(e.endDate AS LocalDate) = :date")
    List<Event> findAllByEndDate(@Param("date") LocalDate date);

    Optional<List<Event>> findBySuscription_uuid(UUID suscription_uuid);
    @Query("""
         SELECT e FROM Event e
         WHERE (
             :keyword IS NULL OR :keyword = ''
             OR LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
             OR LOWER(e.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
             OR LOWER(e.location) LIKE LOWER(CONCAT('%', :keyword, '%'))
         )
     """)
    List<Event> search(@Param("keyword") String keyword);


    @Query("""
        SELECT e FROM Event e
    """)
    List<Event> findAllListEvents();
}
