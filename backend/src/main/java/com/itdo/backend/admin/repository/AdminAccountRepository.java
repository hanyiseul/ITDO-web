package com.itdo.backend.admin.repository;

import com.itdo.backend.admin.entity.AdminAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminAccountRepository extends JpaRepository<AdminAccount, Long> {
    boolean existsByUsername(String username);
}