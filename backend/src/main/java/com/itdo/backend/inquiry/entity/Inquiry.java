package com.itdo.backend.inquiry.entity;

import com.itdo.backend.inquiry.dto.ScheduleType;
import com.itdo.backend.inquiry.dto.ServiceType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@NoArgsConstructor(access= AccessLevel.PROTECTED)
@Entity
@Table(name = "inquiries")
public class Inquiry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            name="name",
            length=255,
            nullable = false
    )
    private String name;

    @Column(
            name="company",
            length=255
    )
    private String company;

    @Column(
            name="phone",
            length=20,
            nullable = false
    )
    private String phone;

    @Column(
            name="email",
            length=255,
            nullable = false
    )
    private String email;

    @ElementCollection
    @CollectionTable(
            name = "inquiry_services",
            joinColumns = @JoinColumn(name = "inquiry_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(
            name = "service_type",
            length = 50,
            nullable = false
    ) // DB 컬럼명, 길이, 필수 여부를 맞춰요.
    private Set<ServiceType> services = new HashSet<>(); // 선택 목록을 빈 Set으로 시작해요.

    @Column(
            name="budget",
            length=255
    )
    private String budget;

    @Enumerated(EnumType.STRING)
    @Column(
            name="schedule",
            length=30
    )
    private ScheduleType schedule;

    @Column(
            name="message",
            length=5000
    )
    private String message;

    @Column(
            name="reference_url",
            length=500
    )
    private String referenceUrl;

    @Column(
            name="privacy_agreed_at",
            nullable = false
    )
    private LocalDateTime privacyAgreedAt;

    @Enumerated(EnumType.STRING)
    @Column(
            name="status",
            length = 20,
            nullable = false
    )
    private InquiryStatus status = InquiryStatus.RECEIVED;

    @Column(
            name="admin_memo",
            length=2000
    )
    private String adminMemo;

    @Column(
            name="attachment_path",
            length=1000
    )
    private String attachmentPath;

    @Column(
            name="attachment_content_type",
            length=255
    )
    private String attachmentContentType;

    @Column(
            name="attachment_original_name",
            length=255
    )
    private String attachmentOriginalName;

    @Column(
            name="attachment_size"
    )
    private Long attachmentSize;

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

    public Inquiry(
                    String name,
                    String company,
                    String phone,
                    String email,
                    Set<ServiceType> services,
                    String budget,
                    ScheduleType schedule,
                    String message,
                    String referenceUrl,
                    LocalDateTime privacyAgreedAt
    ) {
        this.name = name;
        this.company = company;
        this.phone = phone;
        this.email = email;
        if(services != null) this.services.addAll(services);
        this.budget = budget;
        this.schedule = schedule;
        this.message = message;
        this.referenceUrl = referenceUrl;
        this.privacyAgreedAt = privacyAgreedAt;
    }

    // 업로드 된 파일 정보
    public void attachFile(
            String path,
            String originalName,
            String contentType,
            long size

    ) {
        this.attachmentPath = path;
        this.attachmentOriginalName = originalName;
        this.attachmentContentType = contentType;
        this.attachmentSize = size;
    }
}
