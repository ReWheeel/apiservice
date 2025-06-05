package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.swing.text.html.Option;
import java.math.BigInteger;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository  extends JpaRepository<Transaction, UUID> {
    //* For admin & moderator
    Optional<Transaction> findByUuid(UUID uuid);
    Optional<List<Transaction>> findAllByPoints(BigInteger points);
    //* For users
    boolean existsByUserUuidAndRewardUuid(UUID userUuid, UUID rewardUuid);
    Optional<Transaction> findByUserUuidAndRewardUuid(UUID userUuid, UUID rewardUuid);
    List<Transaction>findAllByUser_Uuid(UUID userUuid);
    Optional<List<Transaction>> findAllByRewardUuid(UUID rewardUuid);

    Page<Transaction> findAllByPoints(BigInteger points, Pageable pageable);
}
