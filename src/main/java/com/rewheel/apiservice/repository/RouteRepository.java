package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Route;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RouteRepository extends JpaRepository<Route, Integer> {

    Optional<List<Route>> findByName(String name);

    Optional<Route> findByUuid(UUID uuid);

    List<Route> findAllByUserUuid(UUID uuid);

    Optional<List<Route>>  findAllByOrderByPointsDesc(UUID uuid);

    Optional<List<Route>> findAllByOrderByCreatedAtDesc();

    List<Route> findAllByOrderByDistanceKilometersDesc();

    List<Route> findAllByOrderByDurationMinutesDesc();

    @Query("SELECT r FROM Route r WHERE r.user.uuid = :userUUID")
    Optional<List<Route>> findAllByUserUuidSorted(@Param("userUUID") UUID userUUID, Sort sort);

    Page<Route> findAll(Pageable pageable);
}
