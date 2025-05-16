package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Reward;
import com.rewheel.apiservice.entity.Suscription;
import com.rewheel.apiservice.enums.TypePlan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface SuscriptionRepository extends JpaRepository<Suscription, UUID> {
    Page<Suscription> findAll(Pageable pageable);

    Suscription findByPlan(TypePlan plan);
    Suscription findByPrice(String price);
    Optional<Suscription> findByUuid(UUID uuid);
}
