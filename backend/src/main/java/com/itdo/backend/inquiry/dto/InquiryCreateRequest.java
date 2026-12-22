package com.itdo.backend.inquiry.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class InquiryCreateRequest {
    @NotBlank(message="이름을 입력해 주세요.")
    @Size(min=1, max=255, message="이름을 다시 확인해 주세요.")
    private String name;

    @Size(max=255, message="회사명을 다시 확인해 주세요.")
    private String company;

    @NotBlank(message="연락처를 입력해 주세요.")
    @Size(max=20, message="연락처를 다시 확인해 주세요.")
    @Pattern(regexp = "^[0-9-]{9,20}$", message = "연락처는 숫자와 -만 입력해 주세요.")
    private String phone;

    @NotBlank(message="이메일을 입력해 주세요.")
    @Size(max=255, message="이메일을 다시 확인해 주세요.")
    @Email
    private String email;

    private List<ServiceType> services;

    @Size(max=255, message="예산을 다시 확인해 주세요.")
    private String budget;

    private ScheduleType schedule;

    @Size(max=5000, message="문의 내용을 다시 확인해 주세요.")
    private String message;

    @Size(max=500, message="url을 다시 확인해 주세요.")
    @Pattern(regexp="^https?://.+$", message="참고 사이트 http:// 또는 https:// 주소로 입력 해 주세요.")
    private String referenceUrl;

    @NotNull
    @AssertTrue
    private Boolean privacyAgreed;

    private String website;


}
