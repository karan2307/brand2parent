package com.b2p.repository;

import com.b2p.entity.Confusion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ConfusionRepository extends JpaRepository<Confusion, Long> {
    List<Confusion> findByBrandId(Long brandId);

    @Query("""
        SELECT c FROM Confusion c
        LEFT JOIN FETCH c.brand
        LEFT JOIN FETCH c.wrongCompany
        WHERE c.company.id = :companyId OR c.wrongCompany.id = :companyId
        """)
    List<Confusion> findByCompanyIdOrWrongCompanyId(@Param("companyId") Long companyId);
}
