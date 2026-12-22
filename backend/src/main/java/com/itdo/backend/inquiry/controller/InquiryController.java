package com.itdo.backend.inquiry.controller;

import com.itdo.backend.global.response.ApiResponse;
import com.itdo.backend.global.response.SuccessCode;
import com.itdo.backend.inquiry.dto.InquiryCreateRequest;
import com.itdo.backend.inquiry.service.InquiryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "공개 문의", description = "프로젝트 문의 접수 API")
@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class InquiryController {
    private final InquiryService inquiryService;

    // Swagger
    @Operation(
            summary = "문의 접수",
            description = "multipart/form-data의 request 파트로 프로젝트 문의를 접수합니다."
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "문의 접수 완료"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "잘못된 요청 또는 필수 파트 누락"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "422",
                    description = "입력값 검증 실패"
            )
    })
    @PostMapping(value = "/inquiries", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Long>> inquiry(
            @Valid
            @Parameter(
                    description = "문의 내용 JSON",
                    required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = InquiryCreateRequest.class)
                    )
            )
            @RequestPart("request")
            InquiryCreateRequest request,
            @RequestPart(value="file", required=false)
            MultipartFile file
    ) {
        Long inquiryId = inquiryService.create(request, file);

        return ResponseEntity
                .status(SuccessCode.CREATED.getStatus())
                .body(ApiResponse.success(
                        SuccessCode.CREATED,
                        "문의 등록이 완료되었습니다.",
                        inquiryId
                ));
    }
}
