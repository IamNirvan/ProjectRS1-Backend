package com.iamnirvan.project_rs1.data.models.audit;

import com.iamnirvan.project_rs1.util.Context;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.time.Instant;

@MappedSuperclass
@SuperBuilder
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AuditingWithActor {
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @Column(nullable = false, updatable = false)
    private String createdBy;
    @Column(nullable = false)
    private Instant updatedAt;
    @Column(nullable = false)
    private String updatedBy;

    @PrePersist
    protected void onCreate() {
        final String currentUser = Context.getCurrentUser();
        createdAt = Instant.now();
        createdBy = currentUser;
        updatedAt = Instant.now();
        updatedBy = currentUser;
    }

    @PreUpdate
    protected void onUpdate() {
        final String currentUser = Context.getCurrentUser();
        updatedAt = Instant.now();
        updatedBy = currentUser;
    }
}
