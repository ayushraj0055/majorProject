package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "pharmacies")
public class Pharmacy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false, length = 150)
    private String pharmacyName;

    @Column(nullable = false, length = 100)
    private String licenseNumber;

    @Column(nullable = false, length = 255)
    private String address;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(length = 20)
    private String phone;

    @Column(length = 100)
    private String email;

    private boolean isVerified = true;

    private Double rating = 4.9;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public Pharmacy() {}

    public Pharmacy(Long id, User user, String pharmacyName, String licenseNumber, String address,
                    String city, String phone, String email, boolean isVerified, Double rating) {
        this.id = id;
        this.user = user;
        this.pharmacyName = pharmacyName;
        this.licenseNumber = licenseNumber;
        this.address = address;
        this.city = city;
        this.phone = phone;
        this.email = email;
        this.isVerified = isVerified;
        this.rating = rating;
    }

    public static PharmacyBuilder builder() {
        return new PharmacyBuilder();
    }

    public static class PharmacyBuilder {
        private Long id;
        private User user;
        private String pharmacyName;
        private String licenseNumber;
        private String address;
        private String city;
        private String phone;
        private String email;
        private boolean isVerified = true;
        private Double rating = 4.9;

        PharmacyBuilder() {}

        public PharmacyBuilder id(Long id) { this.id = id; return this; }
        public PharmacyBuilder user(User user) { this.user = user; return this; }
        public PharmacyBuilder pharmacyName(String pharmacyName) { this.pharmacyName = pharmacyName; return this; }
        public PharmacyBuilder licenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; return this; }
        public PharmacyBuilder address(String address) { this.address = address; return this; }
        public PharmacyBuilder city(String city) { this.city = city; return this; }
        public PharmacyBuilder phone(String phone) { this.phone = phone; return this; }
        public PharmacyBuilder email(String email) { this.email = email; return this; }
        public PharmacyBuilder isVerified(boolean isVerified) { this.isVerified = isVerified; return this; }
        public PharmacyBuilder rating(Double rating) { this.rating = rating; return this; }

        public Pharmacy build() {
            return new Pharmacy(id, user, pharmacyName, licenseNumber, address, city, phone, email, isVerified, rating);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getPharmacyName() { return pharmacyName; }
    public void setPharmacyName(String pharmacyName) { this.pharmacyName = pharmacyName; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isVerified() { return isVerified; }
    public void setVerified(boolean verified) { isVerified = verified; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
