package com.itdo.backend.inquiry.service;

import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import com.itdo.backend.inquiry.dto.InquiryCreateRequest;
import com.itdo.backend.inquiry.dto.ScheduleType;
import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.inquiry.entity.Inquiry;
import com.itdo.backend.inquiry.repository.InquiryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class InquiryServiceTest {

    @Mock
    private InquiryRepository inquiryRepository;

    @InjectMocks
    private InquiryService inquiryService;

    // 문의 저장 여부 확인
    @Test
    void createReturnsSavedId() {
        InquiryCreateRequest request = new InquiryCreateRequest();
        ReflectionTestUtils.setField(request, "name", "홍길동");
        ReflectionTestUtils.setField(request, "company", "길동상사");
        ReflectionTestUtils.setField(request, "phone", "010-1234-5678");
        ReflectionTestUtils.setField(request, "email", "hong@example.com");
        ReflectionTestUtils.setField(request, "services", List.of(ServiceType.WEBSITE, ServiceType.DEVOPS));
        ReflectionTestUtils.setField(request, "budget", null);
        ReflectionTestUtils.setField(request, "schedule", ScheduleType.WITHIN_1_MONTH);
        ReflectionTestUtils.setField(request, "message", "홈페이지 제작 문의입니다.");
        ReflectionTestUtils.setField(request, "referenceUrl", "https://example.com");
        ReflectionTestUtils.setField(request, "privacyAgreed", true);

        when(inquiryRepository.save(any(Inquiry.class)))
                .thenAnswer(invocation -> {
                    Inquiry savedInquiry = invocation.getArgument(0);
                    ReflectionTestUtils.setField(savedInquiry, "id", 12L);
                    return savedInquiry;
                });

        Long inquiryId = inquiryService.create(request, null);

        assertEquals(12L, inquiryId);

        ArgumentCaptor<Inquiry> inquiryCaptor = ArgumentCaptor.forClass(Inquiry.class);
        verify(inquiryRepository).save(inquiryCaptor.capture());
        Inquiry savedInquiry = inquiryCaptor.getValue();

        assertEquals("홍길동", savedInquiry.getName());
        assertEquals(Set.of(ServiceType.WEBSITE, ServiceType.DEVOPS), savedInquiry.getServices());
    }

    // 서비스 중복 선택 여부 확인
    @Test
    void createRejectsDuplicateServices() {
        InquiryCreateRequest request = new InquiryCreateRequest();
        ReflectionTestUtils.setField(request, "services", List.of(ServiceType.WEBSITE, ServiceType.WEBSITE));

        BusinessException exception = assertThrows(
                BusinessException.class,
                () -> inquiryService.create(request, null)
        );

        assertEquals(ErrorCode.VALIDATION_ERROR, exception.getErrorCode());
        verify(inquiryRepository, never()).save(any(Inquiry.class));
    }
}

