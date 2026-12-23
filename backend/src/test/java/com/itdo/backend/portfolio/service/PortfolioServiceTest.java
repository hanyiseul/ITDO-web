package com.itdo.backend.portfolio.service;

import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.portfolio.dto.PortfolioResponse;
import com.itdo.backend.portfolio.entity.Portfolio;
import com.itdo.backend.portfolio.repository.PortfolioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Pageable;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PortfolioServiceTest {

    @Mock
    private PortfolioRepository portfolioRepository;

    @InjectMocks
    private PortfolioService portfolioService;

    // 공개 포트폴리오 조회와 DTO 변환 확인
    @Test
    void getPortfoliosReturnsResponses() {
        Portfolio portfolio = new Portfolio(
                "테스트 포트폴리오",
                ServiceType.WEBSITE,
                "홈페이지 제작 프로젝트",
                "/uploads/portfolios/test.webp",
                "https://example.com"
        );
        ReflectionTestUtils.setField(portfolio, "id", 1L);

        when(portfolioRepository.findPublic(
                eq(ServiceType.WEBSITE),
                eq(true),
                any(Pageable.class)
        )).thenReturn(List.of(portfolio));

        List<PortfolioResponse> responses =
                portfolioService.getPortfolios(ServiceType.WEBSITE, true, 10);

        assertEquals(1, responses.size());
        assertEquals(1L, responses.get(0).getId());
        assertEquals("테스트 포트폴리오", responses.get(0).getTitle());
        assertEquals(ServiceType.WEBSITE, responses.get(0).getCategory());

        ArgumentCaptor<Pageable> pageableCaptor =
                ArgumentCaptor.forClass(Pageable.class);
        verify(portfolioRepository).findPublic(
                eq(ServiceType.WEBSITE),
                eq(true),
                pageableCaptor.capture()
        );

        assertEquals(10, pageableCaptor.getValue().getPageSize());
        assertEquals(0, pageableCaptor.getValue().getPageNumber());
    }

    // 조회 개수 범위 오류 확인
    @Test
    void getPortfoliosRejectsInvalidLimit() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> portfolioService.getPortfolios(null, null, 0)
        );

        assertEquals(ErrorCode.INVALID_REQUEST, exception.getErrorCode());
        verify(portfolioRepository, never())
                .findPublic(any(), any(), any(Pageable.class));
    }

    // 문의 전용 카테고리 조회 차단 확인
    @Test
    void getPortfoliosRejectsUndecidedCategory() {
        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> portfolioService.getPortfolios(ServiceType.UNDECIDED, null, 10)
        );

        assertEquals(ErrorCode.INVALID_REQUEST, exception.getErrorCode());
        verify(portfolioRepository, never())
                .findPublic(any(), any(), any(Pageable.class));
    }
}
