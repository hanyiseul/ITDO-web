package com.itdo.backend.portfolio.dto;

import com.itdo.backend.inquiry.dto.ServiceType;
import lombok.Getter;

@Getter
public class PortfolioResponse {
    private Long id;
    private String title;
    private ServiceType category;
    private String thumbnailUrl;
    private String linkUrl;

    public PortfolioResponse(
         Long id,
         String title,
         ServiceType category,
         String thumbnailUrl,
         String linkUrl
    ) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.thumbnailUrl = thumbnailUrl;
        this.linkUrl = linkUrl;
    }
}
