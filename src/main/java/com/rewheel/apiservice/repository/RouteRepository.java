package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Route;
import com.rewheel.apiservice.entity.User;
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
public interface RouteRepository extends JpaRepository<Route, UUID> {

    //* For Admin & Moderators
    Optional<List<Route>> findByName(String name);
    Page<Route> findAll(Pageable pageable);

    //* For users
    Optional<Route> findByUuid(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByPointsDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByCreatedAtDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByDistanceKilometersDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByDurationMinutesDesc(UUID uuid); // Agregamos "Desc" si quieres orden descendente
    Optional<List<Route>> findAllByUserUuidOrderByName(UUID uuid);

    //* For Users, Admin & Moderators
    Optional<List<Route>> findAllByUserUuid(UUID uuid);
}
