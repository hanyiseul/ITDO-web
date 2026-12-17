package com.itdo.backend.admin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class AdminAccountCreateRequest {
    @NotBlank(message="아이디를 입력해 주세요.")
    @Size(max=50, message="아이디를 다시 확인해 주세요.")
    private String username;

    @NotBlank(message="비밀번호를 입력해 주세요.")
    @Size(min=8, max=72, message="비밀번호는 8자 이상 입력해 주세요.")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[^A-Za-z0-9])[\\x21-\\x7E]+$", message="비밀번호는 영문, 숫자, 특수문자를 각각 1자 이상 포함해야 합니다.")
    private String password;

    @NotBlank(message="이름을 입력해 주세요.")
    @Size(max=255, message="이름을 다시 확인해 주세요.")
    private String name;

    @NotBlank(message="이메일을 입력해 주세요.")
    @Size(max=255, message="이메일을 다시 확인해 주세요.")
    @Email(message="이메일 형식이 올바르지 않습니다.")
    private String email;
}
