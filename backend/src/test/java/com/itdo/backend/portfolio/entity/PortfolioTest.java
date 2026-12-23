package com.itdo.backend.portfolio.entity;

import com.itdo.backend.inquiry.dto.ServiceType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PortfolioTest {

    // 포트폴리오 기본값 확인
    @Test
    void newPortfolioStartsVisible() {
        Portfolio portfolio = new Portfolio(
                "테스트 포트폴리오",
                ServiceType.WEBSITE,
                "홈페이지 제작 프로젝트",
                "/uploads/portfolios/test.webp",
                "https://example.com"
        );

        assertEquals("테스트 포트폴리오", portfolio.getTitle());
        assertEquals(ServiceType.WEBSITE, portfolio.getCategory());
        assertTrue(portfolio.isVisible());
        assertFalse(portfolio.isFeatured());
        assertEquals(0, portfolio.getSortOrder());
    }
}
