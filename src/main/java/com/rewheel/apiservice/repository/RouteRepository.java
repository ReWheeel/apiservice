package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Route;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RouteRepository extends JpaRepository<Route, UUID> {

    //* For Admin & Moderators
    Optional<List<Route>> findByName(String name);


    //* For users
    Optional<Route> findByUuid(UUID uuid);

    boolean existsByUuidAndUserUuid(UUID uuid, UUID userUuid);
    Optional<List<Route>> findAllByUserUuidOrderByPointsDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByCreatedAtDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByDistanceKilometersDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByDurationMinutesDesc(UUID uuid);
    Optional<List<Route>> findAllByUserUuidOrderByName(UUID uuid);

    //* For Users, Admin & Moderators
    Optional<List<Route>> findAllByUserUuid(UUID uuid);
}
