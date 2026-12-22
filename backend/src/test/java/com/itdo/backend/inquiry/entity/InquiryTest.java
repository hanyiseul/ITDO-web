package com.itdo.backend.inquiry.entity;

import com.itdo.backend.inquiry.dto.ScheduleType;
import com.itdo.backend.inquiry.dto.ServiceType;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InquiryTest {

    // 문의 기본 상태 확인
    @Test
    void newInquiryStartsAsReceived() {
        Inquiry inquiry = new Inquiry(
                "홍길동",
                null,
                "010-1234-5678",
                "hong@example.com",
                Set.of(ServiceType.WEBSITE),
                null,
                ScheduleType.WITHIN_1_MONTH,
                null,
                null,
                LocalDateTime.of(2026, 12, 21, 10, 0)
        );

        assertEquals(InquiryStatus.RECEIVED, inquiry.getStatus());
        assertEquals(Set.of(ServiceType.WEBSITE), inquiry.getServices());
    }

    // 서비스 미선택 확인
    @Test
    void newInquiryWithoutServicesHasEmptySet() {
        Inquiry inquiry = new Inquiry(
                "홍길동",
                null,
                "010-1234-5678",
                "hong@example.com",
                null,
                null,
                null,
                null,
                null,
                LocalDateTime.of(2026, 12, 21, 10, 0)
        );

        assertTrue(inquiry.getServices().isEmpty());
    }
}

