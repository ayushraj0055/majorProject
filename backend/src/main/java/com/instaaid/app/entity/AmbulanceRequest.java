package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "ambulance_requests")
public class AmbulanceRequest {

    public enum Status {
        REQUESTED,
        ACCEPTED,
        EN_ROUTE,
        ARRIVED,
        COMPLETED,
        CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String requestReference;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ambulance_provider_id")
    private ProviderProfile ambulanceProvider;

    @Column(length = 50)
    private String requestType = "STANDARD_TRANSFER"; // EMERGENCY_ASSISTANCE, STANDARD_TRANSFER, ICU_SUPPORT

    @Column(nullable = false, length = 255)
    private String pickupAddress;

    @Column(length = 100)
    private String pickupCity;

    private Double pickupLatitude;

    private Double pickupLongitude;

    @Column(length = 255)
    private String dropoffAddress;

    @Column(length = 255)
    private String patientCondition;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Status status = Status.REQUESTED;

    private Integer estimatedEtaMinutes = 15;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public AmbulanceRequest() {}

    public AmbulanceRequest(Long id, String requestReference, User patient, ProviderProfile ambulanceProvider,
                            String requestType, String pickupAddress, String pickupCity, Double pickupLatitude,
                            Double pickupLongitude, String dropoffAddress, String patientCondition,
                            Status status, Integer estimatedEtaMinutes) {
        this.id = id;
        this.requestReference = requestReference;
        this.patient = patient;
        this.ambulanceProvider = ambulanceProvider;
        this.requestType = requestType;
        this.pickupAddress = pickupAddress;
        this.pickupCity = pickupCity;
        this.pickupLatitude = pickupLatitude;
        this.pickupLongitude = pickupLongitude;
        this.dropoffAddress = dropoffAddress;
        this.patientCondition = patientCondition;
        this.status = status;
        this.estimatedEtaMinutes = estimatedEtaMinutes;
    }

    public static AmbulanceRequestBuilder builder() {
        return new AmbulanceRequestBuilder();
    }

    public static class AmbulanceRequestBuilder {
        private Long id;
        private String requestReference;
        private User patient;
        private ProviderProfile ambulanceProvider;
        private String requestType = "STANDARD_TRANSFER";
        private String pickupAddress;
        private String pickupCity;
        private Double pickupLatitude;
        private Double pickupLongitude;
        private String dropoffAddress;
        private String patientCondition;
        private Status status = Status.REQUESTED;
        private Integer estimatedEtaMinutes = 15;

        AmbulanceRequestBuilder() {}

        public AmbulanceRequestBuilder id(Long id) { this.id = id; return this; }
        public AmbulanceRequestBuilder requestReference(String requestReference) { this.requestReference = requestReference; return this; }
        public AmbulanceRequestBuilder patient(User patient) { this.patient = patient; return this; }
        public AmbulanceRequestBuilder ambulanceProvider(ProviderProfile ambulanceProvider) { this.ambulanceProvider = ambulanceProvider; return this; }
        public AmbulanceRequestBuilder requestType(String requestType) { this.requestType = requestType; return this; }
        public AmbulanceRequestBuilder pickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; return this; }
        public AmbulanceRequestBuilder pickupCity(String pickupCity) { this.pickupCity = pickupCity; return this; }
        public AmbulanceRequestBuilder pickupLatitude(Double pickupLatitude) { this.pickupLatitude = pickupLatitude; return this; }
        public AmbulanceRequestBuilder pickupLongitude(Double pickupLongitude) { this.pickupLongitude = pickupLongitude; return this; }
        public AmbulanceRequestBuilder dropoffAddress(String dropoffAddress) { this.dropoffAddress = dropoffAddress; return this; }
        public AmbulanceRequestBuilder patientCondition(String patientCondition) { this.patientCondition = patientCondition; return this; }
        public AmbulanceRequestBuilder status(Status status) { this.status = status; return this; }
        public AmbulanceRequestBuilder estimatedEtaMinutes(Integer estimatedEtaMinutes) { this.estimatedEtaMinutes = estimatedEtaMinutes; return this; }

        public AmbulanceRequest build() {
            return new AmbulanceRequest(id, requestReference, patient, ambulanceProvider, requestType, pickupAddress,
                    pickupCity, pickupLatitude, pickupLongitude, dropoffAddress, patientCondition, status, estimatedEtaMinutes);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRequestReference() { return requestReference; }
    public void setRequestReference(String requestReference) { this.requestReference = requestReference; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public ProviderProfile getAmbulanceProvider() { return ambulanceProvider; }
    public void setAmbulanceProvider(ProviderProfile ambulanceProvider) { this.ambulanceProvider = ambulanceProvider; }

    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }

    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }

    public String getPickupCity() { return pickupCity; }
    public void setPickupCity(String pickupCity) { this.pickupCity = pickupCity; }

    public Double getPickupLatitude() { return pickupLatitude; }
    public void setPickupLatitude(Double pickupLatitude) { this.pickupLatitude = pickupLatitude; }

    public Double getPickupLongitude() { return pickupLongitude; }
    public void setPickupLongitude(Double pickupLongitude) { this.pickupLongitude = pickupLongitude; }

    public String getDropoffAddress() { return dropoffAddress; }
    public void setDropoffAddress(String dropoffAddress) { this.dropoffAddress = dropoffAddress; }

    public String getPatientCondition() { return patientCondition; }
    public void setPatientCondition(String patientCondition) { this.patientCondition = patientCondition; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Integer getEstimatedEtaMinutes() { return estimatedEtaMinutes; }
    public void setEstimatedEtaMinutes(Integer estimatedEtaMinutes) { this.estimatedEtaMinutes = estimatedEtaMinutes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
