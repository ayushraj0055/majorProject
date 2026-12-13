package com.instaaid.app.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pharmacy_id", nullable = false)
    private Pharmacy pharmacy;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 150)
    private String genericName;

    @Column(length = 100)
    private String category;

    @Column(length = 50)
    private String dosageForm = "TABLET"; // TABLET, SYRUP, INJECTION, CAPSULE, OINTMENT

    @Column(length = 50)
    private String strength;

    @Column(length = 100)
    private String manufacturer;

    @Column(nullable = false)
    private Double unitPrice;

    @Column(nullable = false)
    private Integer stockQuantity = 100;

    private boolean requiresPrescription = false;

    @Column(columnDefinition = "TEXT")
    private String description;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public Medicine() {}

    public Medicine(Long id, Pharmacy pharmacy, String name, String genericName, String category,
                    String dosageForm, String strength, String manufacturer, Double unitPrice,
                    Integer stockQuantity, boolean requiresPrescription, String description) {
        this.id = id;
        this.pharmacy = pharmacy;
        this.name = name;
        this.genericName = genericName;
        this.category = category;
        this.dosageForm = dosageForm;
        this.strength = strength;
        this.manufacturer = manufacturer;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.requiresPrescription = requiresPrescription;
        this.description = description;
    }

    public static MedicineBuilder builder() {
        return new MedicineBuilder();
    }

    public static class MedicineBuilder {
        private Long id;
        private Pharmacy pharmacy;
        private String name;
        private String genericName;
        private String category;
        private String dosageForm = "TABLET";
        private String strength;
        private String manufacturer;
        private Double unitPrice = 0.0;
        private Integer stockQuantity = 100;
        private boolean requiresPrescription = false;
        private String description;

        MedicineBuilder() {}

        public MedicineBuilder id(Long id) { this.id = id; return this; }
        public MedicineBuilder pharmacy(Pharmacy pharmacy) { this.pharmacy = pharmacy; return this; }
        public MedicineBuilder name(String name) { this.name = name; return this; }
        public MedicineBuilder genericName(String genericName) { this.genericName = genericName; return this; }
        public MedicineBuilder category(String category) { this.category = category; return this; }
        public MedicineBuilder dosageForm(String dosageForm) { this.dosageForm = dosageForm; return this; }
        public MedicineBuilder strength(String strength) { this.strength = strength; return this; }
        public MedicineBuilder manufacturer(String manufacturer) { this.manufacturer = manufacturer; return this; }
        public MedicineBuilder unitPrice(Double unitPrice) { this.unitPrice = unitPrice; return this; }
        public MedicineBuilder stockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; return this; }
        public MedicineBuilder requiresPrescription(boolean requiresPrescription) { this.requiresPrescription = requiresPrescription; return this; }
        public MedicineBuilder description(String description) { this.description = description; return this; }

        public Medicine build() {
            return new Medicine(id, pharmacy, name, genericName, category, dosageForm, strength, manufacturer, unitPrice, stockQuantity, requiresPrescription, description);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Pharmacy getPharmacy() { return pharmacy; }
    public void setPharmacy(Pharmacy pharmacy) { this.pharmacy = pharmacy; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGenericName() { return genericName; }
    public void setGenericName(String genericName) { this.genericName = genericName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDosageForm() { return dosageForm; }
    public void setDosageForm(String dosageForm) { this.dosageForm = dosageForm; }

    public String getStrength() { return strength; }
    public void setStrength(String strength) { this.strength = strength; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }

    public boolean isRequiresPrescription() { return requiresPrescription; }
    public void setRequiresPrescription(boolean requiresPrescription) { this.requiresPrescription = requiresPrescription; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
