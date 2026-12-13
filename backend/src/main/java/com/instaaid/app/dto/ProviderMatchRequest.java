package com.instaaid.app.dto;

public class ProviderMatchRequest {

    private String serviceType;
    private String city;
    private String specialization;
    private Double patientLatitude;
    private Double patientLongitude;
    private Double maxDistanceKm = 50.0;

    public ProviderMatchRequest() {}

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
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

    public Double getMaxDistanceKm() {
        return maxDistanceKm;
    }

    public void setMaxDistanceKm(Double maxDistanceKm) {
        this.maxDistanceKm = maxDistanceKm;
    }
}
