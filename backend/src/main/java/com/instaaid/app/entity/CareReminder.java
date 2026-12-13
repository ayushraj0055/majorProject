package com.instaaid.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "care_reminders")
public class CareReminder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "care_plan_id")
    @JsonIgnore
    private CarePlan carePlan;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @Column(length = 50)
    private String reminderType = "MEDICATION"; // MEDICATION, HYDRATION, EXERCISE, APPOINTMENT

    @Column(nullable = false, length = 150)
    private String title;

    @Column(length = 255)
    private String message;

    @Column(nullable = false)
    private LocalTime reminderTime;

    @Column(length = 50)
    private String frequency = "DAILY"; // DAILY, TWICE_DAILY, WEEKLY

    private boolean isActive = true;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public CareReminder() {}

    public CareReminder(Long id, CarePlan carePlan, User patient, String reminderType, String title,
                        String message, LocalTime reminderTime, String frequency, boolean isActive) {
        this.id = id;
        this.carePlan = carePlan;
        this.patient = patient;
        this.reminderType = reminderType;
        this.title = title;
        this.message = message;
        this.reminderTime = reminderTime;
        this.frequency = frequency;
        this.isActive = isActive;
    }

    public static CareReminderBuilder builder() {
        return new CareReminderBuilder();
    }

    public static class CareReminderBuilder {
        private Long id;
        private CarePlan carePlan;
        private User patient;
        private String reminderType = "MEDICATION";
        private String title;
        private String message;
        private LocalTime reminderTime;
        private String frequency = "DAILY";
        private boolean isActive = true;

        CareReminderBuilder() {}

        public CareReminderBuilder id(Long id) { this.id = id; return this; }
        public CareReminderBuilder carePlan(CarePlan carePlan) { this.carePlan = carePlan; return this; }
        public CareReminderBuilder patient(User patient) { this.patient = patient; return this; }
        public CareReminderBuilder reminderType(String reminderType) { this.reminderType = reminderType; return this; }
        public CareReminderBuilder title(String title) { this.title = title; return this; }
        public CareReminderBuilder message(String message) { this.message = message; return this; }
        public CareReminderBuilder reminderTime(LocalTime reminderTime) { this.reminderTime = reminderTime; return this; }
        public CareReminderBuilder frequency(String frequency) { this.frequency = frequency; return this; }
        public CareReminderBuilder isActive(boolean isActive) { this.isActive = isActive; return this; }

        public CareReminder build() {
            return new CareReminder(id, carePlan, patient, reminderType, title, message, reminderTime, frequency, isActive);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public CarePlan getCarePlan() { return carePlan; }
    public void setCarePlan(CarePlan carePlan) { this.carePlan = carePlan; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public String getReminderType() { return reminderType; }
    public void setReminderType(String reminderType) { this.reminderType = reminderType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalTime getReminderTime() { return reminderTime; }
    public void setReminderTime(LocalTime reminderTime) { this.reminderTime = reminderTime; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
