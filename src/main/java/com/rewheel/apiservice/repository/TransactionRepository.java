package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionRepository  extends JpaRepository<Transaction, UUID> {
    //* For admin & moderator
    Transaction findByUuid(UUID uuid);
    Transaction findByDescription(String description);
    Transaction findByPoints(Integer points);
    Page<Transaction> findAllBy(Pageable pageable);

    //* For users
    Transaction findByUserUuid(UUID userUuid);
    Transaction findByTransactionUuid(UUID transactionUuid);
    Transaction findByRewardUuid(UUID rewardUuid);
    Transaction findByUserUuidAndRewardUuid(UUID userUuid, UUID rewardUuid);


}
