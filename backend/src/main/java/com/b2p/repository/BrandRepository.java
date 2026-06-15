package com.b2p.repository;

import com.b2p.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, Long> {
    Optional<Brand> findBySlug(String slug);

    @Query("""
        SELECT b FROM Brand b
        WHERE LOWER(b.name) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(b.aliases) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(b.category) LIKE LOWER(CONCAT('%', :q, '%'))
        ORDER BY b.name
        """)
    List<Brand> search(@Param("q") String query);

    List<Brand> findBySlugIn(List<String> slugs);
}
