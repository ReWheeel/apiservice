package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.enums.FriendshipStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FriendshipRepository extends JpaRepository<Friendship, UUID> {

    Optional<Friendship> findByFriend_Uuid(UUID friendUuid);

    @Query("""
    SELECT f FROM Friendship f 
    WHERE( (f.user.uuid = :userFrom AND f.friend.uuid = :userTo) 
        OR (f.user.uuid = :userTo AND f.friend.uuid = :userFrom))
    """)
    Optional<Friendship> hasFriendship(@Param("userFrom") UUID userFrom, @Param("userTo") UUID userTo);


    Optional<Friendship> findByUser_UuidAndFriend_Uuid(UUID user, UUID friend);

    @Query("""
        SELECT f FROM Friendship f 
        WHERE (f.user.uuid = :user_uuid OR f.friend.uuid = :user_uuid)
        AND f.status = 'ACCEPTED'
    """)
    List<Friendship> findAllMyFriends(@Param("user_uuid") UUID user_uuid);

    @Query("""
    SELECT f FROM Friendship f 
    WHERE (f.user.uuid = :user_uuid OR f.friend.uuid = :user_uuid)
    AND f.status = 'PENDING'
    AND f.statusDetail = CONCAT('PENDING-', :user_uuid)
    """)
    List<Friendship> findAllMyPendingFriends(@Param("user_uuid") UUID user_uuid);



    @Modifying
    @Query(value = "DELETE FROM friendships WHERE uuid = :uuid", nativeQuery = true)
    @Transactional
    int deleteFriendshipByUuid(@Param("uuid") UUID uuid);

    @Modifying
    @Query(value = "DELETE FROM friendships WHERE (user_uuid = :user1 AND friend_uuid = :user2) OR (user_uuid = :user2 AND friend_uuid = :user1)", nativeQuery = true)
    @Transactional
    int deleteFriendshipByUsers(@Param("user1") UUID user1, @Param("user2") UUID user2);

}

