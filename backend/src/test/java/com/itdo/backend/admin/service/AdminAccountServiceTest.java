package com.itdo.backend.admin.service;

import com.itdo.backend.admin.dto.AdminAccountCreateRequest;
import com.itdo.backend.admin.entity.AdminAccount;
import com.itdo.backend.admin.entity.AdminRole;
import com.itdo.backend.admin.entity.AdminStatus;
import com.itdo.backend.admin.repository.AdminAccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AdminAccountServiceTest {

    @Mock
    private AdminAccountRepository adminAccountRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AdminAccountService adminAccountService;

    @Test
    void registerReturnsId() {
        AdminAccountCreateRequest request = new AdminAccountCreateRequest();

        ReflectionTestUtils.setField(request, "username", "test-admin");
        ReflectionTestUtils.setField(request, "password", "Test123!");
        ReflectionTestUtils.setField(request, "name", "테스트 관리자");
        ReflectionTestUtils.setField(request, "email", "admin@example.com");

        // 아이디 중복 확인 결과 - 중복 아님 가정
        when(adminAccountRepository.existsByUsername("test-admin"))
                .thenReturn(false);

        // 비밀번호 암호화 
        when(passwordEncoder.encode("Test123!"))
                .thenReturn("encoded-password");
        
        // 실제 db 대신 repository에 저장 후 id 반환
        AdminAccount savedAccount = new AdminAccount(
                "test-admin",
                "encoded-password",
                "테스트 관리자",
                "admin@example.com"
        );
        ReflectionTestUtils.setField(savedAccount, "id", 1L);

        // 저장시 위 계정 반환
        when(adminAccountRepository.saveAndFlush(any(AdminAccount.class)))
                .thenReturn(savedAccount);

        // 실제 가입 서비스 실행
        Long actualId = adminAccountService.register(request);

        // 확인
        assertEquals(1L, actualId);

        // Repository 등록된 계정 확인
        ArgumentCaptor<AdminAccount> accountCaptor = ArgumentCaptor.forClass(AdminAccount.class);
        verify(adminAccountRepository).saveAndFlush(accountCaptor.capture());

        AdminAccount submittedAccount = accountCaptor.getValue();

        assertEquals("test-admin", submittedAccount.getUsername());
        assertEquals("테스트 관리자", submittedAccount.getName());
        assertEquals("admin@example.com", submittedAccount.getEmail());

        // 비밀번호 암호화 확인
        assertEquals("encoded-password", submittedAccount.getPassword());

        // 새 가입 계정 확인
        assertEquals(AdminRole.ADMIN, submittedAccount.getRole());
        assertEquals(AdminStatus.PENDING, submittedAccount.getStatus());

    }
}
