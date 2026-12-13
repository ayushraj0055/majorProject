package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "care_plans")
public class CarePlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "doctor_id", nullable = false)
    private ProviderProfile doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String diagnosisSummary;

    @Column(columnDefinition = "TEXT")
    private String clinicalInstructions;

    @Column(columnDefinition = "TEXT")
    private String dietaryAdvice;

    @Column(columnDefinition = "TEXT")
    private String exerciseAdvice;

    private LocalDate followUpDate;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public CarePlan() {}

    public CarePlan(Long id, User patient, ProviderProfile doctor, Booking booking, String title,
                    String diagnosisSummary, String clinicalInstructions, String dietaryAdvice,
                    String exerciseAdvice, LocalDate followUpDate) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.booking = booking;
        this.title = title;
        this.diagnosisSummary = diagnosisSummary;
        this.clinicalInstructions = clinicalInstructions;
        this.dietaryAdvice = dietaryAdvice;
        this.exerciseAdvice = exerciseAdvice;
        this.followUpDate = followUpDate;
    }

    public static CarePlanBuilder builder() {
        return new CarePlanBuilder();
    }

    public static class CarePlanBuilder {
        private Long id;
        private User patient;
        private ProviderProfile doctor;
        private Booking booking;
        private String title;
        private String diagnosisSummary;
        private String clinicalInstructions;
        private String dietaryAdvice;
        private String exerciseAdvice;
        private LocalDate followUpDate;

        CarePlanBuilder() {}

        public CarePlanBuilder id(Long id) { this.id = id; return this; }
        public CarePlanBuilder patient(User patient) { this.patient = patient; return this; }
        public CarePlanBuilder doctor(ProviderProfile doctor) { this.doctor = doctor; return this; }
        public CarePlanBuilder booking(Booking booking) { this.booking = booking; return this; }
        public CarePlanBuilder title(String title) { this.title = title; return this; }
        public CarePlanBuilder diagnosisSummary(String diagnosisSummary) { this.diagnosisSummary = diagnosisSummary; return this; }
        public CarePlanBuilder clinicalInstructions(String clinicalInstructions) { this.clinicalInstructions = clinicalInstructions; return this; }
        public CarePlanBuilder dietaryAdvice(String dietaryAdvice) { this.dietaryAdvice = dietaryAdvice; return this; }
        public CarePlanBuilder exerciseAdvice(String exerciseAdvice) { this.exerciseAdvice = exerciseAdvice; return this; }
        public CarePlanBuilder followUpDate(LocalDate followUpDate) { this.followUpDate = followUpDate; return this; }

        public CarePlan build() {
            return new CarePlan(id, patient, doctor, booking, title, diagnosisSummary, clinicalInstructions, dietaryAdvice, exerciseAdvice, followUpDate);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public ProviderProfile getDoctor() { return doctor; }
    public void setDoctor(ProviderProfile doctor) { this.doctor = doctor; }

    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDiagnosisSummary() { return diagnosisSummary; }
    public void setDiagnosisSummary(String diagnosisSummary) { this.diagnosisSummary = diagnosisSummary; }

    public String getClinicalInstructions() { return clinicalInstructions; }
    public void setClinicalInstructions(String clinicalInstructions) { this.clinicalInstructions = clinicalInstructions; }

    public String getDietaryAdvice() { return dietaryAdvice; }
    public void setDietaryAdvice(String dietaryAdvice) { this.dietaryAdvice = dietaryAdvice; }

    public String getExerciseAdvice() { return exerciseAdvice; }
    public void setExerciseAdvice(String exerciseAdvice) { this.exerciseAdvice = exerciseAdvice; }

    public LocalDate getFollowUpDate() { return followUpDate; }
    public void setFollowUpDate(LocalDate followUpDate) { this.followUpDate = followUpDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
