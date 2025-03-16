package com.rewheel.apiservice.repository;

import com.rewheel.apiservice.entity.Business;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BusinessRepository extends JpaRepository<Business, UUID> {

    Optional<Business> findByName(String name);
    Optional<Business> findByPhone(String phone);
    Optional<Business> findByEmail(String email);
    Optional<Business> findByCategory(String category);
    Optional<Business> findByLocation(String location);
    Optional<Business> findByWebsite(String website);
    Optional<Business> findByStatus(Boolean status);

    Optional<Business> findAllByStatus(Boolean status);
    Optional<Business> findByUuid(UUID uuid);

    @Query("""
        SELECT  b FROM Business b
        WHERE (
            :keyword IS NULL OR :keyword = ''
            OR LOWER(b.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(b.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(b.category) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(b.location) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(b.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(b.website) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
    """)
    Optional<List<Business>> search(@Param("keyword") String keyword);

}
