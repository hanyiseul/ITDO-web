package com.itdo.backend.portfolio.service;

import com.itdo.backend.portfolio.dto.PortfolioResponse;
import com.itdo.backend.portfolio.entity.Portfolio;
import com.itdo.backend.portfolio.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortfolioService {
    private final PortfolioRepository portfolioRepository;

    public List<PortfolioResponse> getPortfolios() {
        return portfolioRepository.findPublic()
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
