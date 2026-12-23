package com.itdo.backend.inquiry.controller;

import com.itdo.backend.config.SecurityConfig;
import com.itdo.backend.inquiry.dto.InquiryCreateRequest;
import com.itdo.backend.inquiry.service.InquiryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(
        controllers = InquiryController.class,
        properties = "ITDO_CORS_ORIGINS=http://localhost:3000"
)
@Import(SecurityConfig.class)
class InquiryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InquiryService inquiryService;

    @Test
    void inquirySuccess() throws Exception {
        // 문의 접수와 첨부파일 저장 요청 성공 확인
        when(inquiryService.create(any(InquiryCreateRequest.class), any()))
                .thenReturn(201L);

        mockMvc.perform(
                        multipart("/api/public/inquiries")
                                .file(requestPart(validRequest()))
                                .file(filePart())
                )
                .andExpect(status().isCreated()) // 201 확인
                .andExpect(jsonPath("$.success").value(true)) // 성공 응답 확인
                .andExpect(jsonPath("$.code").value("CREATED")) // 생성 코드 확인
                .andExpect(jsonPath("$.data").value(201)); // 생성된 문의 ID 확인

        verify(inquiryService).create(
                any(InquiryCreateRequest.class),
                any()
        );
    }

    @Test
    void inquirySuccessWithoutFile() throws Exception {
        // 첨부파일 없이 문의 접수 가능 여부 확인
        when(inquiryService.create(any(InquiryCreateRequest.class), isNull()))
                .thenReturn(202L);

        mockMvc.perform(
                        multipart("/api/public/inquiries")
                                .file(requestPart(validRequest()))
                )
                .andExpect(status().isCreated()) // 201 확인
                .andExpect(jsonPath("$.data").value(202)); // 생성된 문의 ID 확인

        verify(inquiryService).create(
                any(InquiryCreateRequest.class),
                isNull()
        );
    }

    @Test
    void inquiryInvalid() throws Exception {
        // 이름이 비어 있을 때 입력 검증 실패 확인
        mockMvc.perform(
                        multipart("/api/public/inquiries")
                                .file(requestPart("""
                                        {
                                          "name": " ",
                                          "phone": "010-1234-5678",
                                          "email": "hong@example.com",
                                          "privacyAgreed": true
                                        }
                                        """))
                )
                .andExpect(status().isUnprocessableEntity()) // 422 확인
                .andExpect(jsonPath("$.success").value(false)) // 실패 응답 확인
                .andExpect(jsonPath("$.code").value("VALIDATION_ERROR")) // 검증 오류 코드 확인
                .andExpect(jsonPath("$.data.name").value("이름을 입력해 주세요.")); // 이름 오류 메시지 확인

        verify(inquiryService, never())
                .create(any(InquiryCreateRequest.class), any()); // 검증 실패 시 서비스 미호출 확인
    }

    private MockMultipartFile requestPart(String json) {
        return new MockMultipartFile(
                "request",
                "request.json",
                MediaType.APPLICATION_JSON_VALUE,
                json.getBytes(StandardCharsets.UTF_8)
        );
    }

    private MockMultipartFile filePart() {
        return new MockMultipartFile(
                "file",
                "brief.pdf",
                MediaType.APPLICATION_PDF_VALUE,
                "fake pdf".getBytes(StandardCharsets.UTF_8)
        );
    }

    private String validRequest() {
        return """
                {
                  "name": "홍길동",
                  "company": "길동상사",
                  "phone": "010-1234-5678",
                  "email": "hong@example.com",
                  "services": ["WEBSITE"],
                  "schedule": "WITHIN_1_MONTH",
                  "message": "홈페이지 제작 문의입니다.",
                  "referenceUrl": "https://example.com",
                  "privacyAgreed": true
                }
                """;
    }
}
