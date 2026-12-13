package com.instaaid.app.dto;

public class ProviderMatchResponse {

    private Long providerId;
    private String providerName;
    private String serviceType;
    private String specialization;
    private Double rating;
    private Double hourlyRate;
    private Double distanceKm;
    private Double serviceRadiusKm;
    private String clinicAddress;
    private boolean verified;
    private boolean available;
    private Double matchScore;
    private String explanation;

    public ProviderMatchResponse() {}

    public ProviderMatchResponse(Long providerId, String providerName, String serviceType,
                                String specialization, Double rating, Double hourlyRate,
                                Double distanceKm, Double serviceRadiusKm, String clinicAddress,
                                boolean verified, boolean available, Double matchScore, String explanation) {
        this.providerId = providerId;
        this.providerName = providerName;
        this.serviceType = serviceType;
        this.specialization = specialization;
        this.rating = rating;
        this.hourlyRate = hourlyRate;
        this.distanceKm = distanceKm;
        this.serviceRadiusKm = serviceRadiusKm;
        this.clinicAddress = clinicAddress;
        this.verified = verified;
        this.available = available;
        this.matchScore = matchScore;
        this.explanation = explanation;
    }

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(Double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public Double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public Double getServiceRadiusKm() {
        return serviceRadiusKm;
    }

    public void setServiceRadiusKm(Double serviceRadiusKm) {
        this.serviceRadiusKm = serviceRadiusKm;
    }

    public String getClinicAddress() {
        return clinicAddress;
    }

    public void setClinicAddress(String clinicAddress) {
        this.clinicAddress = clinicAddress;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Double getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(Double matchScore) {
        this.matchScore = matchScore;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }
}
