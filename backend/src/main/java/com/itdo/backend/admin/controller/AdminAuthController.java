package com.itdo.backend.admin.controller;

import com.itdo.backend.admin.dto.AdminAccountCreateRequest;
import com.itdo.backend.admin.service.AdminAccountService;
import com.itdo.backend.global.response.ApiResponse;
import com.itdo.backend.global.response.SuccessCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "관리자 인증", description = "관리자 가입 및 인증 API")
@RestController
@RequestMapping("/api/admin/auth")
@RequiredArgsConstructor
public class AdminAuthController {
    private final AdminAccountService adminAccountService;

    @Operation(
            summary = "관리자 가입 신청",
            description = "새 관리자 계정을 승인 대기 상태로 신청합니다."
    )
    // 문서에 정의된 성공과 대표 오류 응답을 보여줘요.
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "가입 신청 완료"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "이미 사용 중인 아이디"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "422",
                    description = "입력값 검증 실패"
            )
    })
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<Long>> signup(
            @Valid
            @RequestBody
            AdminAccountCreateRequest request
    ) {
        Long adminId = adminAccountService.register(request);

        return ResponseEntity
                .status(SuccessCode.CREATED.getStatus())
                .body(ApiResponse.success(
                        SuccessCode.CREATED,
                        "관리자 가입 신청이 완료되었습니다.",
                        adminId
                ));
    }
}
