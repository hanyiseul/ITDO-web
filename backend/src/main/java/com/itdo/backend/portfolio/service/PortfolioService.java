package com.itdo.backend.portfolio.service;

import com.itdo.backend.global.exception.BusinessException;
import com.itdo.backend.global.exception.ErrorCode;
import com.itdo.backend.inquiry.dto.ServiceType;
import com.itdo.backend.portfolio.dto.PortfolioResponse;
import com.itdo.backend.portfolio.entity.Portfolio;
import com.itdo.backend.portfolio.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortfolioService {
    private final PortfolioRepository portfolioRepository;

    public List<PortfolioResponse> getPortfolios(
            ServiceType category,
            Boolean featured,
            int limit
    ) {
        if (limit < 1 || limit > 50) {
            throw new BusinessException(ErrorCode.INVALID_REQUEST);
        }

        if (category == ServiceType.UNDECIDED) {
            throw new BusinessException(ErrorCode.INVALID_REQUEST);
        }

        Pageable pageable = PageRequest.of(0, limit);

        return portfolioRepository.findPublic(category, featured, pageable)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PortfolioResponse toResponse(Portfolio portfolio) {
        return new PortfolioResponse(
                portfolio.getId(),
                portfolio.getTitle(),
                portfolio.getCategory(),
                portfolio.getThumbnailPath(),
                portfolio.getLinkUrl()
        );
    }
}
