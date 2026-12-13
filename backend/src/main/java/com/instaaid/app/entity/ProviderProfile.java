package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "provider_profiles")
public class ProviderProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false, length = 50)
    private String serviceType; // DOCTOR, HOME_NURSE, AMBULANCE, PHARMACY

    @Column(length = 150)
    private String specialization;

    @Column(length = 255)
    private String qualifications;

    private Integer experienceYears = 0;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private Double hourlyRate = 0.0;

    private Double rating = 5.0;

    private Integer totalReviews = 0;

    private boolean isVerified = true;

    private boolean isAvailable = true;

    private Double serviceRadiusKm = 25.0;

    @Column(length = 255)
    private String clinicAddress;

    private Double clinicLatitude;

    private Double clinicLongitude;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public ProviderProfile() {}

    public ProviderProfile(Long id, User user, String serviceType, String specialization,
                           String qualifications, Integer experienceYears, String bio,
                           Double hourlyRate, Double rating, Integer totalReviews,
                           boolean isVerified, boolean isAvailable, Double serviceRadiusKm,
                           String clinicAddress, Double clinicLatitude, Double clinicLongitude) {
        this.id = id;
        this.user = user;
        this.serviceType = serviceType;
        this.specialization = specialization;
        this.qualifications = qualifications;
        this.experienceYears = experienceYears;
        this.bio = bio;
        this.hourlyRate = hourlyRate;
        this.rating = rating;
        this.totalReviews = totalReviews;
        this.isVerified = isVerified;
        this.isAvailable = isAvailable;
        this.serviceRadiusKm = serviceRadiusKm;
        this.clinicAddress = clinicAddress;
        this.clinicLatitude = clinicLatitude;
        this.clinicLongitude = clinicLongitude;
    }

    public static ProviderProfileBuilder builder() {
        return new ProviderProfileBuilder();
    }

    public static class ProviderProfileBuilder {
        private Long id;
        private User user;
        private String serviceType;
        private String specialization;
        private String qualifications;
        private Integer experienceYears = 0;
        private String bio;
        private Double hourlyRate = 0.0;
        private Double rating = 5.0;
        private Integer totalReviews = 0;
        private boolean isVerified = true;
        private boolean isAvailable = true;
        private Double serviceRadiusKm = 25.0;
        private String clinicAddress;
        private Double clinicLatitude;
        private Double clinicLongitude;

        ProviderProfileBuilder() {}

        public ProviderProfileBuilder id(Long id) { this.id = id; return this; }
        public ProviderProfileBuilder user(User user) { this.user = user; return this; }
        public ProviderProfileBuilder serviceType(String serviceType) { this.serviceType = serviceType; return this; }
        public ProviderProfileBuilder specialization(String specialization) { this.specialization = specialization; return this; }
        public ProviderProfileBuilder qualifications(String qualifications) { this.qualifications = qualifications; return this; }
        public ProviderProfileBuilder experienceYears(Integer experienceYears) { this.experienceYears = experienceYears; return this; }
        public ProviderProfileBuilder bio(String bio) { this.bio = bio; return this; }
        public ProviderProfileBuilder hourlyRate(Double hourlyRate) { this.hourlyRate = hourlyRate; return this; }
        public ProviderProfileBuilder rating(Double rating) { this.rating = rating; return this; }
        public ProviderProfileBuilder totalReviews(Integer totalReviews) { this.totalReviews = totalReviews; return this; }
        public ProviderProfileBuilder isVerified(boolean isVerified) { this.isVerified = isVerified; return this; }
        public ProviderProfileBuilder isAvailable(boolean isAvailable) { this.isAvailable = isAvailable; return this; }
        public ProviderProfileBuilder serviceRadiusKm(Double serviceRadiusKm) { this.serviceRadiusKm = serviceRadiusKm; return this; }
        public ProviderProfileBuilder clinicAddress(String clinicAddress) { this.clinicAddress = clinicAddress; return this; }
        public ProviderProfileBuilder clinicLatitude(Double clinicLatitude) { this.clinicLatitude = clinicLatitude; return this; }
        public ProviderProfileBuilder clinicLongitude(Double clinicLongitude) { this.clinicLongitude = clinicLongitude; return this; }

        public ProviderProfile build() {
            return new ProviderProfile(id, user, serviceType, specialization, qualifications, experienceYears, bio,
                    hourlyRate, rating, totalReviews, isVerified, isAvailable, serviceRadiusKm, clinicAddress, clinicLatitude, clinicLongitude);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getQualifications() { return qualifications; }
    public void setQualifications(String qualifications) { this.qualifications = qualifications; }

    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public Double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(Double hourlyRate) { this.hourlyRate = hourlyRate; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getTotalReviews() { return totalReviews; }
    public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public Double getServiceRadiusKm() { return serviceRadiusKm; }
    public void setServiceRadiusKm(Double serviceRadiusKm) { this.serviceRadiusKm = serviceRadiusKm; }

    public String getClinicAddress() { return clinicAddress; }
    public void setClinicAddress(String clinicAddress) { this.clinicAddress = clinicAddress; }

    public Double getClinicLatitude() { return clinicLatitude; }
    public void setClinicLatitude(Double clinicLatitude) { this.clinicLatitude = clinicLatitude; }

    public Double getClinicLongitude() { return clinicLongitude; }
    public void setClinicLongitude(Double clinicLongitude) { this.clinicLongitude = clinicLongitude; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
