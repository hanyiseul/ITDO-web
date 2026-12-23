package com.itdo.backend.portfolio.repository;

import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.portfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    @Query("""
        select p
        from Portfolio p
        where p.visible = true
            and(:category is null or p.category = :category)
            and(:featured is null or p.featured = :featured)
        order by p.sortOrder asc, p.id desc
    """)
    List<Portfolio> findPublic(
            @Param("category") ServiceType category,
            @Param("featured") Boolean featured,
            Pageable pageable
    );
}
