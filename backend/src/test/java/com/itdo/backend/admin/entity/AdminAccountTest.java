package com.itdo.backend.admin.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdminAccountTest {

    @Test
    void newAdminAccountStartsAsPendingAdmin() {
        AdminAccount account = new AdminAccount(
                "test-admin",
                "encoded-password",
                "테스트 관리자",
                "admin@example.com"
        );

        assertEquals(AdminRole.ADMIN, account.getRole());
        assertEquals(AdminStatus.PENDING, account.getStatus());
    }
}
