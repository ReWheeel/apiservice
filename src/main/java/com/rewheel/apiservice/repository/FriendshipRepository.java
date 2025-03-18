package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Friendship;
import com.rewheel.apiservice.enums.FriendshipStatus;
import org.springframework.data.jpa.repository.JpaRepository;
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
        WHERE (f.user.uuid = :userFrom AND f.friend.uuid = :userTo) 
            OR (f.user.uuid = :userTo AND f.friend.uuid = :userFrom)
        """)
    Friendship hasFriendship(@Param("userFrom") UUID userFrom,
                          @Param("userTo") UUID userTo);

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
    """)
    List<Friendship> findAllMyPendingFriends(@Param("user_uuid") UUID user_uuid);

}

