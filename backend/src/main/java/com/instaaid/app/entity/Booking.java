package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "bookings")
public class Booking {

    public enum Status {
        PENDING,
        CONFIRMED,
        COMPLETED,
        CANCELLED,
        REASSIGNMENT_REQUIRED
    }

    public enum ReassignmentStatus {
        NONE,
        PENDING_SELECTION,
        REASSIGNED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String bookingReference;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "provider_id", nullable = false)
    private ProviderProfile provider;

    @Column(nullable = false, length = 50)
    private String serviceType; // DOCTOR, HOME_NURSE, AMBULANCE

    @Column(length = 100)
    private String serviceName;

    @Column(nullable = false)
    private LocalDate scheduledDate;

    @Column(nullable = false)
    private LocalTime scheduledTime;

    private Double durationHours = 1.0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Status status = Status.CONFIRMED;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private Double totalFee = 0.0;

    @Column(length = 255)
    private String patientAddress;

    private Double patientLatitude;

    private Double patientLongitude;

    @Column(length = 50)
    private String cancelledBy;

    @Column(length = 255)
    private String cancellationReason;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private ReassignmentStatus reassignmentStatus = ReassignmentStatus.NONE;

    private Long previousProviderId;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Booking() {}

    public Booking(Long id, String bookingReference, User patient, ProviderProfile provider,
                   String serviceType, String serviceName, LocalDate scheduledDate,
                   LocalTime scheduledTime, Double durationHours, Status status, String notes,
                   Double totalFee, String patientAddress, Double patientLatitude,
                   Double patientLongitude, String cancelledBy, String cancellationReason,
                   ReassignmentStatus reassignmentStatus, Long previousProviderId) {
        this.id = id;
        this.bookingReference = bookingReference;
        this.patient = patient;
        this.provider = provider;
        this.serviceType = serviceType;
        this.serviceName = serviceName;
        this.scheduledDate = scheduledDate;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.status = status;
        this.notes = notes;
        this.totalFee = totalFee;
        this.patientAddress = patientAddress;
        this.patientLatitude = patientLatitude;
        this.patientLongitude = patientLongitude;
        this.cancelledBy = cancelledBy;
        this.cancellationReason = cancellationReason;
        this.reassignmentStatus = reassignmentStatus;
        this.previousProviderId = previousProviderId;
    }

    public static BookingBuilder builder() {
        return new BookingBuilder();
    }

    public static class BookingBuilder {
        private Long id;
        private String bookingReference;
        private User patient;
        private ProviderProfile provider;
        private String serviceType;
        private String serviceName;
        private LocalDate scheduledDate;
        private LocalTime scheduledTime;
        private Double durationHours = 1.0;
        private Status status = Status.CONFIRMED;
        private String notes;
        private Double totalFee = 0.0;
        private String patientAddress;
        private Double patientLatitude;
        private Double patientLongitude;
        private String cancelledBy;
        private String cancellationReason;
        private ReassignmentStatus reassignmentStatus = ReassignmentStatus.NONE;
        private Long previousProviderId;

        BookingBuilder() {}

        public BookingBuilder id(Long id) { this.id = id; return this; }
        public BookingBuilder bookingReference(String bookingReference) { this.bookingReference = bookingReference; return this; }
        public BookingBuilder patient(User patient) { this.patient = patient; return this; }
        public BookingBuilder provider(ProviderProfile provider) { this.provider = provider; return this; }
        public BookingBuilder serviceType(String serviceType) { this.serviceType = serviceType; return this; }
        public BookingBuilder serviceName(String serviceName) { this.serviceName = serviceName; return this; }
        public BookingBuilder scheduledDate(LocalDate scheduledDate) { this.scheduledDate = scheduledDate; return this; }
        public BookingBuilder scheduledTime(LocalTime scheduledTime) { this.scheduledTime = scheduledTime; return this; }
        public BookingBuilder durationHours(Double durationHours) { this.durationHours = durationHours; return this; }
        public BookingBuilder status(Status status) { this.status = status; return this; }
        public BookingBuilder notes(String notes) { this.notes = notes; return this; }
        public BookingBuilder totalFee(Double totalFee) { this.totalFee = totalFee; return this; }
        public BookingBuilder patientAddress(String patientAddress) { this.patientAddress = patientAddress; return this; }
        public BookingBuilder patientLatitude(Double patientLatitude) { this.patientLatitude = patientLatitude; return this; }
        public BookingBuilder patientLongitude(Double patientLongitude) { this.patientLongitude = patientLongitude; return this; }
        public BookingBuilder cancelledBy(String cancelledBy) { this.cancelledBy = cancelledBy; return this; }
        public BookingBuilder cancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; return this; }
        public BookingBuilder reassignmentStatus(ReassignmentStatus reassignmentStatus) { this.reassignmentStatus = reassignmentStatus; return this; }
        public BookingBuilder previousProviderId(Long previousProviderId) { this.previousProviderId = previousProviderId; return this; }

        public Booking build() {
            return new Booking(id, bookingReference, patient, provider, serviceType, serviceName, scheduledDate,
                    scheduledTime, durationHours, status, notes, totalFee, patientAddress, patientLatitude,
                    patientLongitude, cancelledBy, cancellationReason, reassignmentStatus, previousProviderId);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBookingReference() { return bookingReference; }
    public void setBookingReference(String bookingReference) { this.bookingReference = bookingReference; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public ProviderProfile getProvider() { return provider; }
    public void setProvider(ProviderProfile provider) { this.provider = provider; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public LocalDate getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDate scheduledDate) { this.scheduledDate = scheduledDate; }

    public LocalTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalTime scheduledTime) { this.scheduledTime = scheduledTime; }

    public Double getDurationHours() { return durationHours; }
    public void setDurationHours(Double durationHours) { this.durationHours = durationHours; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Double getTotalFee() { return totalFee; }
    public void setTotalFee(Double totalFee) { this.totalFee = totalFee; }

    public String getPatientAddress() { return patientAddress; }
    public void setPatientAddress(String patientAddress) { this.patientAddress = patientAddress; }

    public Double getPatientLatitude() { return patientLatitude; }
    public void setPatientLatitude(Double patientLatitude) { this.patientLatitude = patientLatitude; }

    public Double getPatientLongitude() { return patientLongitude; }
    public void setPatientLongitude(Double patientLongitude) { this.patientLongitude = patientLongitude; }

    public String getCancelledBy() { return cancelledBy; }
    public void setCancelledBy(String cancelledBy) { this.cancelledBy = cancelledBy; }

    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) { this.cancellationReason = cancellationReason; }

    public ReassignmentStatus getReassignmentStatus() { return reassignmentStatus; }
    public void setReassignmentStatus(ReassignmentStatus reassignmentStatus) { this.reassignmentStatus = reassignmentStatus; }

    public Long getPreviousProviderId() { return previousProviderId; }
    public void setPreviousProviderId(Long previousProviderId) { this.previousProviderId = previousProviderId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
