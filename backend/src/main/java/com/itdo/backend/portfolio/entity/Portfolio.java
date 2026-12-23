package com.itdo.backend.portfolio.entity;

import com.itdo.backend.inquiry.dto.ServiceType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name="portfolios")
public class Portfolio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name = "title",
            length = 100,
            nullable = false
    )
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "category",
            length = 50,
            nullable = false
    )
    private ServiceType category;

    @Column(
            name = "description",
            length = 1000
    )
    private String description;

    @Column(
            name = "thumbnail_path",
            length = 1000,
            nullable = false
    )
    private String thumbnailPath;

    @Column(
            name = "link_url",
            length = 500
    )
    private String linkUrl;

    @Column(
            name = "visible",
            nullable = false
    )
    private boolean visible = true;

    @Column(
            name = "featured",
            nullable = false
    )
    private boolean featured = false;

    @Column(
            name = "sort_order",
            nullable = false
    )
    private Integer sortOrder = 0;

    @Generated(event = EventType.INSERT)
    @Column(
            name="created_at",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    @Generated(event = {EventType.INSERT, EventType.UPDATE})
    @Column(
            name = "updated_at",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private LocalDateTime updatedAt;

    public Portfolio(
            String title,
            ServiceType category,
            String description,
            String thumbnailPath,
            String linkUrl
    ) {
        this.title = title;
        this.category = category;
        this.description = description;
        this.thumbnailPath = thumbnailPath;
        this.linkUrl = linkUrl;
    }
}
