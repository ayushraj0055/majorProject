package com.instaaid.app.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class BookingRequest {

    private Long providerId;
    private String serviceType;
    private String serviceName;
    private LocalDate scheduledDate;
    private LocalTime scheduledTime;
    private Double durationHours = 1.0;
    private Double totalFee;
    private String notes;
    private String patientAddress;
    private Double patientLatitude;
    private Double patientLongitude;

    public BookingRequest() {}

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public LocalTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public Double getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(Double durationHours) {
        this.durationHours = durationHours;
    }

    public Double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(Double totalFee) {
        this.totalFee = totalFee;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getPatientAddress() {
        return patientAddress;
    }

    public void setPatientAddress(String patientAddress) {
        this.patientAddress = patientAddress;
    }

    public Double getPatientLatitude() {
        return patientLatitude;
    }

    public void setPatientLatitude(Double patientLatitude) {
        this.patientLatitude = patientLatitude;
    }

    public Double getPatientLongitude() {
        return patientLongitude;
    }

    public void setPatientLongitude(Double patientLongitude) {
        this.patientLongitude = patientLongitude;
    }
}
