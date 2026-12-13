package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient_subscriptions")
public class PatientSubscription {

    public enum Status {
        ACTIVE,
        CANCELLED,
        EXPIRED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plan_id", nullable = false)
    private SubscriptionPlan plan;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Status status = Status.ACTIVE;

    @Column(length = 50)
    private String billingCycle = "MONTHLY";

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    private boolean autoRenew = true;

    @Column(length = 50)
    private String paymentStatus = "SIMULATED_PAID";

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public PatientSubscription() {}

    public PatientSubscription(Long id, User patient, SubscriptionPlan plan, Status status,
                               String billingCycle, LocalDate startDate, LocalDate endDate,
                               boolean autoRenew, String paymentStatus) {
        this.id = id;
        this.patient = patient;
        this.plan = plan;
        this.status = status;
        this.billingCycle = billingCycle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.autoRenew = autoRenew;
        this.paymentStatus = paymentStatus;
    }

    public static PatientSubscriptionBuilder builder() {
        return new PatientSubscriptionBuilder();
    }

    public static class PatientSubscriptionBuilder {
        private Long id;
        private User patient;
        private SubscriptionPlan plan;
        private Status status = Status.ACTIVE;
        private String billingCycle = "MONTHLY";
        private LocalDate startDate;
        private LocalDate endDate;
        private boolean autoRenew = true;
        private String paymentStatus = "SIMULATED_PAID";

        PatientSubscriptionBuilder() {}

        public PatientSubscriptionBuilder id(Long id) { this.id = id; return this; }
        public PatientSubscriptionBuilder patient(User patient) { this.patient = patient; return this; }
        public PatientSubscriptionBuilder plan(SubscriptionPlan plan) { this.plan = plan; return this; }
        public PatientSubscriptionBuilder status(Status status) { this.status = status; return this; }
        public PatientSubscriptionBuilder billingCycle(String billingCycle) { this.billingCycle = billingCycle; return this; }
        public PatientSubscriptionBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public PatientSubscriptionBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public PatientSubscriptionBuilder autoRenew(boolean autoRenew) { this.autoRenew = autoRenew; return this; }
        public PatientSubscriptionBuilder paymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; return this; }

        public PatientSubscription build() {
            return new PatientSubscription(id, patient, plan, status, billingCycle, startDate, endDate, autoRenew, paymentStatus);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public SubscriptionPlan getPlan() { return plan; }
    public void setPlan(SubscriptionPlan plan) { this.plan = plan; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getBillingCycle() { return billingCycle; }
    public void setBillingCycle(String billingCycle) { this.billingCycle = billingCycle; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public boolean isAutoRenew() { return autoRenew; }
    public void setAutoRenew(boolean autoRenew) { this.autoRenew = autoRenew; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
