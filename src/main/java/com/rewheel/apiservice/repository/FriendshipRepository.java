package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.enums.FriendshipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FriendshipRepository extends JpaRepository<Friendship, UUID> {
    Optional<Friendship> findByFriendshipUUID(UUID friendshipId);
    Optional<Friendship> findByUserOneAndUserTwo(UUID userOne, UUID userTwo);

    List<Friendship> findByStatus(FriendshipStatus status);
    List<Friendship> findByUserOne(UUID userId);
    List<Friendship> findByUserTwo(UUID userId);
    Optional<Friendship> findByUserOneAndUserTwoAndStatus(UUID userOne, UUID userTwo, FriendshipStatus status);

    boolean existsByUserOneAndUserTwoAndStatus(UUID userOne, UUID userTwo, FriendshipStatus status);
    long countByUserOneAndStatus(UUID userId, FriendshipStatus status);
    long countByUserTwoAndStatus(UUID userId, FriendshipStatus status);
    void deleteByUserOneAndUserTwo(UUID userOne, UUID userTwo);
}
