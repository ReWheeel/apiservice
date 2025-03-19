package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.enums.TypePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SuscriptionRepository extends JpaRepository<Suscription, UUID> {
    Suscription findByPlan(TypePlan plan);

    Suscription findByPrice(String price);

    Optional<Suscription> findByUuid(UUID uuid);
}
