package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "caregiver_authorizations",
       uniqueConstraints = @UniqueConstraint(columnNames = {"patient_id", "caregiver_id"}))
public class CaregiverAuthorization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "caregiver_id", nullable = false)
    private User caregiver;

    @Column(length = 50)
    private String relationship = "FAMILY_MEMBER"; // SPOUSE, CHILD, PARENT, SIBLING, GUARDIAN

    @Column(length = 50)
    private String permissionLevel = "FULL_CARE"; // VIEW_ONLY, FULL_CARE

    private boolean isActive = true;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime authorizedAt;

    public CaregiverAuthorization() {}

    public CaregiverAuthorization(Long id, User patient, User caregiver, String relationship, String permissionLevel, boolean isActive) {
        this.id = id;
        this.patient = patient;
        this.caregiver = caregiver;
        this.relationship = relationship;
        this.permissionLevel = permissionLevel;
        this.isActive = isActive;
    }

    public static CaregiverAuthorizationBuilder builder() {
        return new CaregiverAuthorizationBuilder();
    }

    public static class CaregiverAuthorizationBuilder {
        private Long id;
        private User patient;
        private User caregiver;
        private String relationship = "FAMILY_MEMBER";
        private String permissionLevel = "FULL_CARE";
        private boolean isActive = true;

        CaregiverAuthorizationBuilder() {}

        public CaregiverAuthorizationBuilder id(Long id) { this.id = id; return this; }
        public CaregiverAuthorizationBuilder patient(User patient) { this.patient = patient; return this; }
        public CaregiverAuthorizationBuilder caregiver(User caregiver) { this.caregiver = caregiver; return this; }
        public CaregiverAuthorizationBuilder relationship(String relationship) { this.relationship = relationship; return this; }
        public CaregiverAuthorizationBuilder permissionLevel(String permissionLevel) { this.permissionLevel = permissionLevel; return this; }
        public CaregiverAuthorizationBuilder isActive(boolean isActive) { this.isActive = isActive; return this; }

        public CaregiverAuthorization build() {
            return new CaregiverAuthorization(id, patient, caregiver, relationship, permissionLevel, isActive);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public User getCaregiver() { return caregiver; }
    public void setCaregiver(User caregiver) { this.caregiver = caregiver; }

    public String getRelationship() { return relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }

    public String getPermissionLevel() { return permissionLevel; }
    public void setPermissionLevel(String permissionLevel) { this.permissionLevel = permissionLevel; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDateTime getAuthorizedAt() { return authorizedAt; }
    public void setAuthorizedAt(LocalDateTime authorizedAt) { this.authorizedAt = authorizedAt; }
}
