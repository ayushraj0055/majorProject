package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    public enum Status {
        PENDING_VERIFICATION,
        VERIFIED,
        REJECTED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private ProviderProfile doctor;

    @Column(length = 100)
    private String doctorName;

    @Column(columnDefinition = "TEXT")
    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Status status = Status.PENDING_VERIFICATION;

    @Column(length = 255)
    private String verificationNotes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "verified_by_pharmacy_id")
    private Pharmacy verifiedByPharmacy;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime uploadedAt;

    private LocalDateTime verifiedAt;

    public Prescription() {}

    public Prescription(Long id, User patient, ProviderProfile doctor, String doctorName,
                        String imageUrl, String notes, Status status, String verificationNotes,
                        Pharmacy verifiedByPharmacy, LocalDateTime verifiedAt) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.doctorName = doctorName;
        this.imageUrl = imageUrl;
        this.notes = notes;
        this.status = status;
        this.verificationNotes = verificationNotes;
        this.verifiedByPharmacy = verifiedByPharmacy;
        this.verifiedAt = verifiedAt;
    }

    public static PrescriptionBuilder builder() {
        return new PrescriptionBuilder();
    }

    public static class PrescriptionBuilder {
        private Long id;
        private User patient;
        private ProviderProfile doctor;
        private String doctorName;
        private String imageUrl;
        private String notes;
        private Status status = Status.PENDING_VERIFICATION;
        private String verificationNotes;
        private Pharmacy verifiedByPharmacy;
        private LocalDateTime verifiedAt;

        PrescriptionBuilder() {}

        public PrescriptionBuilder id(Long id) { this.id = id; return this; }
        public PrescriptionBuilder patient(User patient) { this.patient = patient; return this; }
        public PrescriptionBuilder doctor(ProviderProfile doctor) { this.doctor = doctor; return this; }
        public PrescriptionBuilder doctorName(String doctorName) { this.doctorName = doctorName; return this; }
        public PrescriptionBuilder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public PrescriptionBuilder notes(String notes) { this.notes = notes; return this; }
        public PrescriptionBuilder status(Status status) { this.status = status; return this; }
        public PrescriptionBuilder verificationNotes(String verificationNotes) { this.verificationNotes = verificationNotes; return this; }
        public PrescriptionBuilder verifiedByPharmacy(Pharmacy verifiedByPharmacy) { this.verifiedByPharmacy = verifiedByPharmacy; return this; }
        public PrescriptionBuilder verifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; return this; }

        public Prescription build() {
            return new Prescription(id, patient, doctor, doctorName, imageUrl, notes, status, verificationNotes, verifiedByPharmacy, verifiedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public ProviderProfile getDoctor() { return doctor; }
    public void setDoctor(ProviderProfile doctor) { this.doctor = doctor; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getVerificationNotes() { return verificationNotes; }
    public void setVerificationNotes(String verificationNotes) { this.verificationNotes = verificationNotes; }

    public Pharmacy getVerifiedByPharmacy() { return verifiedByPharmacy; }
    public void setVerifiedByPharmacy(Pharmacy verifiedByPharmacy) { this.verifiedByPharmacy = verifiedByPharmacy; }

    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }
}
