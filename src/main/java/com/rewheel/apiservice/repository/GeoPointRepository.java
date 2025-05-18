package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface GeoPointRepository extends JpaRepository<Route, UUID> {

}
