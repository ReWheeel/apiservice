package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Reward;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RewardRepository extends JpaRepository<Reward, UUID> {
    Optional<Reward> findByUuid(UUID uuid);

    Optional<List<Reward>> findALlByPoints(BigInteger points);

//    Optional<Reward> findAllByBusinessAndUuid(Business business, UUID uuid);

    Page<Reward> findAll(Pageable pageable);
    Page<Reward> findAllByStatus(Boolean status, PageRequest pageRequest);
    @Query("""
        SELECT t FROM Transaction t
        JOIN t.user u
        JOIN t.reward r
        WHERE u.uuid = :userUuid
    """)
    Optional<List<Reward>> findAllByUserUuid(@Param("userUuid") UUID userUuid);


    @Query("""
    SELECT r FROM Reward r
    WHERE r.uuid NOT IN (
        SELECT t.reward.uuid FROM Transaction t
        WHERE t.user.uuid = :userUuid
    )
""")
    List<Reward> findRewardsNotRedeemedByUser(@Param("userUuid") UUID userUuid);

}
