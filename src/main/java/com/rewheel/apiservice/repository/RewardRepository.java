package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Reward;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;
import java.util.Optional;
import java.util.UUID;

public interface RewardRepository extends JpaRepository<Reward, UUID> {
    Optional<Reward> findByName(String name);
    Optional<Reward> findByUuid(UUID uuid);
    Optional<Reward> findByPoints(BigInteger points);
    Optional<Reward> findByDescription(String description);
    Optional<Reward> findByStatus(Boolean status);
    Optional<Reward> findAllByStatus(Boolean status);

    Page<Reward> findAll(Pageable pageable);

}
