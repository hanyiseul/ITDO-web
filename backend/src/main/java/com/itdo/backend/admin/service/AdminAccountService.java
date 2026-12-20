package com.itdo.backend.admin.service;

import com.itdo.backend.admin.dto.AdminAccountCreateRequest;
import com.itdo.backend.admin.entity.AdminAccount;
import com.itdo.backend.admin.repository.AdminAccountRepository;
import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminAccountService {
    private final AdminAccountRepository adminAccountRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Long register(AdminAccountCreateRequest request) {
        if (adminAccountRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException(ErrorCode.DUPLICATE_USERNAME);
        }
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        AdminAccount adminAccount = new AdminAccount(
                request.getUsername(),
                encodedPassword,
                request.getName(),
                request.getEmail()
        );

        try {
            AdminAccount savedAccount = adminAccountRepository.saveAndFlush(adminAccount);
            return savedAccount.getId();
        } catch (DataIntegrityViolationException e) {
            throw new BusinessException(ErrorCode.DUPLICATE_USERNAME);
        }
    }
}
