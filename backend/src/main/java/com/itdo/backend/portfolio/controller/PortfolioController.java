package com.itdo.backend.portfolio.controller;

import com.itdo.backend.global.response.ApiResponse;
import com.itdo.backend.global.response.SuccessCode;
import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.portfolio.dto.PortfolioResponse;
import com.itdo.backend.portfolio.service.PortfolioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "공개 포트폴리오", description = "공개 포트폴리오 조회 API")
@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class PortfolioController {
    private final PortfolioService portfolioService;

    @Operation(
            summary = "공개 포트폴리오 목록 조회",
            description = "공개 상태인 포트폴리오를 필터와 정렬 기준에 따라 조회합니다. 결과가 없으면 빈 배열을 반환합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "조회 성공. 결과가 없으면 빈 배열 반환"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 요청"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "서버 또는 데이터베이스 처리 오류"
            )
    })
    @GetMapping("/portfolios")
    public ResponseEntity<ApiResponse<List<PortfolioResponse>>> getPortfolios(
            @Parameter(description = "포트폴리오 분야")
            @RequestParam(required = false) ServiceType category,
            @Parameter(description = "대표 포트폴리오만 조회할지 여부")
            @RequestParam(required = false) Boolean featured,
            @Parameter(description = "최대 조회 개수 (1~50)", example = "20")
            @RequestParam(defaultValue = "50") int limit
    ) {
        List<PortfolioResponse> portfolios =
                portfolioService.getPortfolios(category, featured, limit);

        return ResponseEntity.ok(
                ApiResponse.success(SuccessCode.SUCCESS, portfolios)
        );
    }

}
