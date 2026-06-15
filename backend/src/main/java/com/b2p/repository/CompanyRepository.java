package com.b2p.repository;

import com.b2p.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findBySlug(String slug);
    long countByIsPublicTrue();
    long countByIsPublicFalse();

    @Query("""
        SELECT c FROM Company c
        WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(c.ticker) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(c.sector) LIKE LOWER(CONCAT('%', :q, '%'))
        ORDER BY c.name
        """)
    List<Company> search(@Param("q") String query);
}
