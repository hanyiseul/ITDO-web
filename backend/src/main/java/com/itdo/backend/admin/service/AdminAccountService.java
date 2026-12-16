package com.itdo.backend.admin.service;

import com.itdo.backend.admin.dto.AdminAccountCreateRequest;
import com.itdo.backend.admin.entity.AdminAccount;
import com.itdo.backend.admin.repository.AdminAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminAccountService {
    private final AdminAccountRepository adminAccountRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminAccountService(AdminAccountRepository adminAccountRepository, PasswordEncoder passwordEncoder) {
        this.adminAccountRepository = adminAccountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Long register(AdminAccountCreateRequest request) {
        if(adminAccountRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("이미 사용 중인 아이디 입니다.");
        }
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        AdminAccount adminAccount = new AdminAccount(
                request.getUsername(),
                encodedPassword,
                request.getName(),
                request.getEmail()
        );

        AdminAccount savedAccount = adminAccountRepository.save(adminAccount);
        return savedAccount.getId();
    }
}
