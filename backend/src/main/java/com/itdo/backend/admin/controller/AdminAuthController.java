package com.itdo.backend.admin.controller;

import com.itdo.backend.admin.dto.AdminAccountCreateRequest;
import com.itdo.backend.admin.service.AdminAccountService;
import com.itdo.backend.global.response.ApiResponse;
import com.itdo.backend.global.response.SuccessCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/auth")
@RequiredArgsConstructor
public class AdminAuthController {
    private final AdminAccountService adminAccountService;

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
