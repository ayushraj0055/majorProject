package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medicine_orders")
public class MedicineOrder {

    public enum Status {
        PENDING_VERIFICATION,
        VERIFIED,
        CONFIRMED,
        PREPARING,
        OUT_FOR_DELIVERY,
        DELIVERED,
        CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String orderReference;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private User patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pharmacy_id", nullable = false)
    private Pharmacy pharmacy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    @Column(nullable = false)
    private Double totalAmount = 0.0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Status status = Status.PENDING_VERIFICATION;

    @Column(nullable = false, length = 255)
    private String deliveryAddress;

    @Column(length = 100)
    private String deliveryCity;

    @Column(length = 20)
    private String contactPhone;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public MedicineOrder() {}

    public MedicineOrder(Long id, String orderReference, User patient, Pharmacy pharmacy,
                         Prescription prescription, Double totalAmount, Status status,
                         String deliveryAddress, String deliveryCity, String contactPhone) {
        this.id = id;
        this.orderReference = orderReference;
        this.patient = patient;
        this.pharmacy = pharmacy;
        this.prescription = prescription;
        this.totalAmount = totalAmount;
        this.status = status;
        this.deliveryAddress = deliveryAddress;
        this.deliveryCity = deliveryCity;
        this.contactPhone = contactPhone;
    }

    public static MedicineOrderBuilder builder() {
        return new MedicineOrderBuilder();
    }

    public static class MedicineOrderBuilder {
        private Long id;
        private String orderReference;
        private User patient;
        private Pharmacy pharmacy;
        private Prescription prescription;
        private Double totalAmount = 0.0;
        private Status status = Status.PENDING_VERIFICATION;
        private String deliveryAddress;
        private String deliveryCity;
        private String contactPhone;

        MedicineOrderBuilder() {}

        public MedicineOrderBuilder id(Long id) { this.id = id; return this; }
        public MedicineOrderBuilder orderReference(String orderReference) { this.orderReference = orderReference; return this; }
        public MedicineOrderBuilder patient(User patient) { this.patient = patient; return this; }
        public MedicineOrderBuilder pharmacy(Pharmacy pharmacy) { this.pharmacy = pharmacy; return this; }
        public MedicineOrderBuilder prescription(Prescription prescription) { this.prescription = prescription; return this; }
        public MedicineOrderBuilder totalAmount(Double totalAmount) { this.totalAmount = totalAmount; return this; }
        public MedicineOrderBuilder status(Status status) { this.status = status; return this; }
        public MedicineOrderBuilder deliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; return this; }
        public MedicineOrderBuilder deliveryCity(String deliveryCity) { this.deliveryCity = deliveryCity; return this; }
        public MedicineOrderBuilder contactPhone(String contactPhone) { this.contactPhone = contactPhone; return this; }

        public MedicineOrder build() {
            return new MedicineOrder(id, orderReference, patient, pharmacy, prescription, totalAmount, status, deliveryAddress, deliveryCity, contactPhone);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderReference() { return orderReference; }
    public void setOrderReference(String orderReference) { this.orderReference = orderReference; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }

    public Pharmacy getPharmacy() { return pharmacy; }
    public void setPharmacy(Pharmacy pharmacy) { this.pharmacy = pharmacy; }

    public Prescription getPrescription() { return prescription; }
    public void setPrescription(Prescription prescription) { this.prescription = prescription; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }

    public String getDeliveryCity() { return deliveryCity; }
    public void setDeliveryCity(String deliveryCity) { this.deliveryCity = deliveryCity; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
