package com.itdo.backend.admin.controller;

import com.itdo.backend.admin.dto.AdminAccountCreateRequest;
import com.itdo.backend.admin.service.AdminAccountService;
import com.itdo.backend.config.SecurityConfig;
import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = AdminAuthController.class,
        properties = "ITDO_CORS_ORIGINS=http://localhost:3000"
)
@Import(SecurityConfig.class)
public class AdminAuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AdminAccountService adminAccountService;

    @Test
    void signupSuccess() throws Exception {
        when(
                adminAccountService.register(
                        any(AdminAccountCreateRequest.class)
                )
        ).thenReturn(101L);

        mockMvc.perform(
                post("/api/admin/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                                "username": "testadmin",
                                "password": "Test1234!",
                                "name": "테스트 관리자",
                                "email": "admin@example.com"
                            }
                        """)
        )
        .andExpect(status().isCreated()) // 201 확인
        .andExpect(jsonPath("$.success").value(true)) // JSON의 success 확인
        .andExpect(jsonPath("$.code").value("CREATED")) // JSON의 code 값 확인
        .andExpect(jsonPath("$.data").value(101)); // JSON의 data 값 ID 반환 확인
    }

    @Test
    void signupInvalid() throws Exception {
        mockMvc.perform(
                post("/api/admin/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON) // 요청 본문이 JSON이라고 지정해요.
                        .content("""
                            {
                              "username": "",
                              "password": "Test1234!",
                              "name": "테스트 관리자",
                              "email": "admin@example.com"
                            }
                        """)
        )
        .andExpect(status().isUnprocessableEntity()) // 422 확인
        .andExpect(jsonPath("$.success").value(false)) // 실패 응답 확인
        .andExpect(jsonPath("$.code").value("VALIDATION_ERROR")) // 입력 검증 오류 확인
        .andExpect(jsonPath("$.data.username").value("아이디를 입력해 주세요.")); // 아이디 오류 메시지 확인

        verify(adminAccountService, never())
                .register(any(AdminAccountCreateRequest.class)); // 가입 서비스 호출 확인
    }

    @Test
    void signupDuplicate() throws Exception {
        when(
                adminAccountService.register( // 가입 서비스 메서드 지정
                        any(AdminAccountCreateRequest.class)
                )
        ).thenThrow(new BusinessException(ErrorCode.DUPLICATE_USERNAME));

        mockMvc.perform(
                        post("/api/admin/auth/signup")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                          "username": "testadmin",
                                          "password": "Test1234!",
                                          "name": "테스트 관리자",
                                          "email": "admin@example.com"
                                        }
                                        """)
                )
                .andExpect(status().isConflict()) // 409 확인
                .andExpect(jsonPath("$.success").value(false)) // 실패 응답 확인
                .andExpect(jsonPath("$.code").value("DUPLICATE_USERNAME")) // 중복 아이디 오류 확인
                .andExpect(jsonPath("$.message").value("이미 사용 중인 아이디입니다.")); //오류 메시지 확인
    }
}
