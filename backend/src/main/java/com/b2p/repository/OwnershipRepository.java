package com.b2p.repository;

import com.b2p.entity.Ownership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OwnershipRepository extends JpaRepository<Ownership, Long> {
    @Query("SELECT o FROM Ownership o JOIN FETCH o.company WHERE o.brand.id = :brandId")
    List<Ownership> findByBrandId(@Param("brandId") Long brandId);

    @Query("SELECT o FROM Ownership o JOIN FETCH o.brand WHERE o.company.id = :companyId")
    List<Ownership> findByCompanyId(@Param("companyId") Long companyId);
}
