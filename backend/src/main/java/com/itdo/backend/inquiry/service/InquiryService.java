package com.itdo.backend.inquiry.service;

import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import com.itdo.backend.inquiry.dto.InquiryCreateRequest;
import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.inquiry.entity.Inquiry;
import com.itdo.backend.inquiry.repository.InquiryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class InquiryService {
    private final InquiryRepository inquiryRepository;

    @Transactional
    public Long create(InquiryCreateRequest request) {
        List<ServiceType> requestedServices  = request.getServices();
        Set<ServiceType> services = new HashSet<>();

        // 중복 요청 확인
        if(requestedServices != null) {
            services.addAll(requestedServices);

            if(services.size() != requestedServices.size()) {
                throw new BusinessException(ErrorCode.VALIDATION_ERROR);
            }
        }

        Inquiry inquiry = new Inquiry(
                request.getName(),
                request.getCompany(),
                request.getPhone(),
                request.getEmail(),
                services,
                request.getBudget(),
                request.getSchedule(),
                request.getMessage(),
                request.getReferenceUrl(),
                LocalDateTime.now()
        );

        Inquiry savedInquiry = inquiryRepository.save(inquiry);

        return savedInquiry.getId();
    }
}
