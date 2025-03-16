package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository  extends JpaRepository<Transaction, UUID> {
    //* For admin & moderator
    Optional<Transaction> findByUuid(UUID uuid);
    List<Optional<Transaction>> findByPoints(Integer points);
    Page<Transaction> findAllTransactions(Pageable pageable);

    //* For users
    Optional<Transaction> findByUserUuidAndRewardUuid(UUID userUuid, UUID rewardUuid);
    Optional<List<Transaction>> findAllByUser_Uuid(UUID userUuid);
    Optional<List<Transaction>> findAllByRewardUuid(UUID rewardUuid);

    //* In this part I will search for transactions by their description, points, or user_uuid
    //* I create this function beacause JPA doesn't support search by multiple columns
    //* ItsDragon99(Oliver)
    @Query("""
    SELECT t FROM Transaction t
    WHERE (
        :keyword IS NULL OR :keyword = ''
        OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(t.points) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(t.user.uuid) LIKE LOWER(CONCAT('%', :keyword, '%'))
    )
    """)
    Optional<List<Transaction>> search(@Param("keyword") String keyword);

}
