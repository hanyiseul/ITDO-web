package com.itdo.backend.portfolio.repository;

import com.itdo.backend.portfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {
    @Query("""
        select p
        from Portfolio p
        where p.visible = true
        order by p.sortOrder asc, p.id desc
    """)
    List<Portfolio> findPublic();
}
