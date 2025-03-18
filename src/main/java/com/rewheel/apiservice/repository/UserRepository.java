package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository  extends JpaRepository<User, UUID> {
    User findByNickname(String nickname);
    User findByPhone(String phone);
//    User findByEmail(String email);
//    Page<User> findAll(Pageable pageable);
    Optional<User> findByEmail(String email);

    Optional<User> findByUuid(UUID uuid);
    //* In this part I will search for users by their nickname, name, or email
    //* I create this function beacause JPA doesn't support search by multiple columns
    //* ItsDragon99(Oliver)
    @Query("""
    SELECT u FROM User u
    WHERE (
        :keyword IS NULL OR :keyword = ''
        OR LOWER(u.nickname) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(u.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
    )
    """)
    Optional<List<User>> search(@Param("keyword") String keyword);

}
