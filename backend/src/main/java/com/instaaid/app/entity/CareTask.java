package com.instaaid.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "care_tasks")
public class CareTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "care_plan_id", nullable = false)
    @JsonIgnore
    private CarePlan carePlan;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nurse_id")
    private ProviderProfile nurse;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 50)
    private String taskType = "NURSING_CARE"; // NURSING_CARE, VITALS_CHECK, MEDICATION, PHYSICAL_THERAPY

    private LocalDate dueDate;

    private LocalTime dueTime;

    private boolean isCompleted = false;

    private LocalDateTime completedAt;

    @Column(columnDefinition = "TEXT")
    private String handoverNotes;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public CareTask() {}

    public CareTask(Long id, CarePlan carePlan, User patient, ProviderProfile nurse, String title,
                    String description, String taskType, LocalDate dueDate, LocalTime dueTime,
                    boolean isCompleted, LocalDateTime completedAt, String handoverNotes) {
        this.id = id;
        this.carePlan = carePlan;
        this.patient = patient;
        this.nurse = nurse;
        this.title = title;
        this.description = description;
        this.taskType = taskType;
        this.dueDate = dueDate;
        this.dueTime = dueTime;
        this.isCompleted = isCompleted;
        this.completedAt = completedAt;
        this.handoverNotes = handoverNotes;
    }

    public static CareTaskBuilder builder() {
        return new CareTaskBuilder();
    }

    public static class CareTaskBuilder {
        private Long id;
        private CarePlan carePlan;
        private User patient;
        private ProviderProfile nurse;
        private String title;
        private String description;
        private String taskType = "NURSING_CARE";
        private LocalDate dueDate;
        private LocalTime dueTime;
        private boolean isCompleted = false;
        private LocalDateTime completedAt;
        private String handoverNotes;

        CareTaskBuilder() {}

        public CareTaskBuilder id(Long id) { this.id = id; return this; }
        public CareTaskBuilder carePlan(CarePlan carePlan) { this.carePlan = carePlan; return this; }
        public CareTaskBuilder patient(User patient) { this.patient = patient; return this; }
        public CareTaskBuilder nurse(ProviderProfile nurse) { this.nurse = nurse; return this; }
        public CareTaskBuilder title(String title) { this.title = title; return this; }
        public CareTaskBuilder description(String description) { this.description = description; return this; }
        public CareTaskBuilder taskType(String taskType) { this.taskType = taskType; return this; }
        public CareTaskBuilder dueDate(LocalDate dueDate) { this.dueDate = dueDate; return this; }
        public CareTaskBuilder dueTime(LocalTime dueTime) { this.dueTime = dueTime; return this; }
        public CareTaskBuilder isCompleted(boolean isCompleted) { this.isCompleted = isCompleted; return this; }
        public CareTaskBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }
        public CareTaskBuilder handoverNotes(String handoverNotes) { this.handoverNotes = handoverNotes; return this; }

        public CareTask build() {
            return new CareTask(id, carePlan, patient, nurse, title, description, taskType, dueDate, dueTime, isCompleted, completedAt, handoverNotes);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public CarePlan getCarePlan() { return carePlan; }
    public void setCarePlan(CarePlan carePlan) { this.carePlan = carePlan; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public ProviderProfile getNurse() { return nurse; }
    public void setNurse(ProviderProfile nurse) { this.nurse = nurse; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalTime getDueTime() { return dueTime; }
    public void setDueTime(LocalTime dueTime) { this.dueTime = dueTime; }

    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public String getHandoverNotes() { return handoverNotes; }
    public void setHandoverNotes(String handoverNotes) { this.handoverNotes = handoverNotes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
