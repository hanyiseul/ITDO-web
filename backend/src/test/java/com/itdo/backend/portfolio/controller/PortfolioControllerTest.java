package com.itdo.backend.portfolio.controller;

import com.itdo.backend.config.SecurityConfig;
import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.portfolio.dto.PortfolioResponse;
import com.itdo.backend.portfolio.service.PortfolioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = PortfolioController.class,
        properties = "ITDO_CORS_ORIGINS=http://localhost:3000"
)
@Import(SecurityConfig.class)
class PortfolioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PortfolioService portfolioService;

    @Test
    void getPortfoliosSuccess() throws Exception {
        // 공개 포트폴리오 목록 조회 성공 확인
        when(portfolioService.getPortfolios(null, null, 50))
                .thenReturn(List.of(response()));

        mockMvc.perform(
                        get("/api/public/portfolios")
                )
                .andExpect(status().isOk()) // 200 확인
                .andExpect(jsonPath("$.success").value(true)) // 성공 응답 확인
                .andExpect(jsonPath("$.code").value("SUCCESS")) // 성공 코드 확인
                .andExpect(jsonPath("$.data[0].id").value(1)) // 포트폴리오 ID 확인
                .andExpect(jsonPath("$.data[0].category").value("WEBSITE")); // 분야 확인

        verify(portfolioService).getPortfolios(null, null, 50); // 기본 필터 전달 확인
    }

    @Test
    void getPortfoliosEmpty() throws Exception {
        // 조회 결과가 없을 때 빈 배열 반환 확인
        when(portfolioService.getPortfolios(null, null, 50))
                .thenReturn(List.of());

        mockMvc.perform(
                        get("/api/public/portfolios")
                )
                .andExpect(status().isOk()) // 200 확인
                .andExpect(jsonPath("$.success").value(true)) // 성공 응답 확인
                .andExpect(jsonPath("$.data").isEmpty()); // 빈 목록 확인
    }

    @Test
    void getPortfoliosWithFilters() throws Exception {
        // 분야·대표 여부·조회 개수 필터 전달 확인
        when(portfolioService.getPortfolios(ServiceType.WEBSITE, true, 10))
                .thenReturn(List.of(response()));

        mockMvc.perform(
                        get("/api/public/portfolios")
                                .param("category", "WEBSITE")
                                .param("featured", "true")
                                .param("limit", "10")
                )
                .andExpect(status().isOk()) // 200 확인
                .andExpect(jsonPath("$.data[0].title").value("테스트 포트폴리오")); // 제목 확인

        verify(portfolioService)
                .getPortfolios(ServiceType.WEBSITE, true, 10); // 필터 전달 확인
    }

    @Test
    void getPortfoliosInvalidLimit() throws Exception {
        // 조회 개수가 범위를 벗어나면 400 반환 확인
        when(portfolioService.getPortfolios(null, null, 0))
                .thenThrow(new BusinessException(ErrorCode.INVALID_REQUEST));

        mockMvc.perform(
                        get("/api/public/portfolios")
                                .param("limit", "0")
                )
                .andExpect(status().isBadRequest()) // 400 확인
                .andExpect(jsonPath("$.success").value(false)) // 실패 응답 확인
                .andExpect(jsonPath("$.code").value("INVALID_REQUEST")); // 오류 코드 확인
    }

    @Test
    void getPortfoliosInvalidCategory() throws Exception {
        // 존재하지 않는 Enum 값이면 400 반환 확인
        mockMvc.perform(
                        get("/api/public/portfolios")
                                .param("category", "UNKNOWN")
                )
                .andExpect(status().isBadRequest()) // 400 확인
                .andExpect(jsonPath("$.success").value(false)) // 실패 응답 확인
                .andExpect(jsonPath("$.code").value("INVALID_REQUEST")); // 오류 코드 확인
    }

    private PortfolioResponse response() {
        return new PortfolioResponse(
                1L,
                "테스트 포트폴리오",
                ServiceType.WEBSITE,
                "/uploads/portfolios/test.webp",
                "https://example.com"
        );
    }
}
