package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String actionType; // PROVIDER_CANCELLATION, BACKUP_MATCHING_TRIGGERED, REASSIGNMENT_CONFIRMED, PRESCRIPTION_VERIFIED

    @Column(nullable = false, length = 100)
    private String entityName;

    private Long entityId;

    private Long performedByUserId;

    @Column(columnDefinition = "TEXT")
    private String detailsJson;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public AuditLog() {}

    public AuditLog(Long id, String actionType, String entityName, Long entityId, Long performedByUserId, String detailsJson) {
        this.id = id;
        this.actionType = actionType;
        this.entityName = entityName;
        this.entityId = entityId;
        this.performedByUserId = performedByUserId;
        this.detailsJson = detailsJson;
    }

    public static AuditLogBuilder builder() {
        return new AuditLogBuilder();
    }

    public static class AuditLogBuilder {
        private Long id;
        private String actionType;
        private String entityName;
        private Long entityId;
        private Long performedByUserId;
        private String detailsJson;

        AuditLogBuilder() {}

        public AuditLogBuilder id(Long id) { this.id = id; return this; }
        public AuditLogBuilder actionType(String actionType) { this.actionType = actionType; return this; }
        public AuditLogBuilder entityName(String entityName) { this.entityName = entityName; return this; }
        public AuditLogBuilder entityId(Long entityId) { this.entityId = entityId; return this; }
        public AuditLogBuilder performedByUserId(Long performedByUserId) { this.performedByUserId = performedByUserId; return this; }
        public AuditLogBuilder detailsJson(String detailsJson) { this.detailsJson = detailsJson; return this; }

        public AuditLog build() {
            return new AuditLog(id, actionType, entityName, entityId, performedByUserId, detailsJson);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }

    public String getEntityName() { return entityName; }
    public void setEntityName(String entityName) { this.entityName = entityName; }

    public Long getEntityId() { return entityId; }
    public void setEntityId(Long entityId) { this.entityId = entityId; }

    public Long getPerformedByUserId() { return performedByUserId; }
    public void setPerformedByUserId(Long performedByUserId) { this.performedByUserId = performedByUserId; }

    public String getDetailsJson() { return detailsJson; }
    public void setDetailsJson(String detailsJson) { this.detailsJson = detailsJson; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
