package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository  extends JpaRepository<User, UUID> {
    User findByNickname(String nickname);
    User findByPhone(String phone);
//    User findByEmail(String email);
    Page<User> findAll(Pageable pageable);
    Optional<User> findByEmail(String email);
}
