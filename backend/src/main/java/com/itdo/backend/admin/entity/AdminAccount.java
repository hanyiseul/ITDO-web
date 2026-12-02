package com.itdo.backend.admin.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import java.time.LocalDateTime;

@Entity
@Table(name = "admin_accounts")
public class AdminAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(
            name = "username",
            length = 50,
            nullable = false,
            unique = true
    )
    private String username;

    @Column(
            name = "password",
            length = 255,
            nullable = false
    )
    private String password;

    @Column(
            name = "name",
            length = 255,
            nullable = false
    )
    private String name;

    @Column(
            name = "email",
            length = 255,
            nullable = false
    )
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "role",
            length = 50,
            nullable = false
    )
    private AdminRole role;

    @Enumerated(EnumType.STRING)
    @Column(
            name = "status",
            length = 20,
            nullable = false
    )
    private AdminStatus status;

    @Column(
            name = "master_slot",
            nullable = true,
            insertable = false,
            updatable = false
    )
    private Byte masterSlot;

    @Column(
            name = "processed_by",
            nullable = true
    )
    private Long processedBy;

    @Column(
            name = "processed_at",
            nullable = true
    )
    private LocalDateTime processedAt;

    @Column(
            name = "rejection_reason",
            length = 500
    )
    private String rejectionReason;

    @Generated(event = EventType.INSERT)
    @Column(
            name = "created_at",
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

    protected AdminAccount() {}

    public AdminAccount(
            String username,
            String encodedPassword,
            String name,
            String email
    ) {
        this.username = username;
        this.password = encodedPassword;
        this.name = name;
        this.email = email;
        this.role = AdminRole.ADMIN;
        this.status = AdminStatus.PENDING;
    }

    public Long getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public AdminRole getRole() {
        return role;
    }
    public AdminStatus getStatus() {
        return status;
    }
    public Byte getMasterSlot() {
        return masterSlot;
    }
    public Long getProcessedBy() {
        return processedBy;
    }
    public LocalDateTime getProcessedAt() {
        return processedAt;
    }
    public String getRejectionReason() {
        return rejectionReason;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}


