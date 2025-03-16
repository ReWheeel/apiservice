package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Suscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface SuscriptionRepository extends JpaRepository<Suscription, UUID> {
    Suscription findByName(String name);
    Suscription findByPrice(String email);
}
