package com.instaaid.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    @JsonIgnore
    private MedicineOrder order;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medicine_id", nullable = false)
    private Medicine medicine;

    @Column(nullable = false, length = 150)
    private String medicineName;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Double unitPrice;

    @Column(nullable = false)
    private Double subtotal;

    public OrderItem() {}

    public OrderItem(Long id, MedicineOrder order, Medicine medicine, String medicineName, Integer quantity, Double unitPrice, Double subtotal) {
        this.id = id;
        this.order = order;
        this.medicine = medicine;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = subtotal;
    }

    public static OrderItemBuilder builder() {
        return new OrderItemBuilder();
    }

    public static class OrderItemBuilder {
        private Long id;
        private MedicineOrder order;
        private Medicine medicine;
        private String medicineName;
        private Integer quantity;
        private Double unitPrice;
        private Double subtotal;

        OrderItemBuilder() {}

        public OrderItemBuilder id(Long id) { this.id = id; return this; }
        public OrderItemBuilder order(MedicineOrder order) { this.order = order; return this; }
        public OrderItemBuilder medicine(Medicine medicine) { this.medicine = medicine; return this; }
        public OrderItemBuilder medicineName(String medicineName) { this.medicineName = medicineName; return this; }
        public OrderItemBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public OrderItemBuilder unitPrice(Double unitPrice) { this.unitPrice = unitPrice; return this; }
        public OrderItemBuilder subtotal(Double subtotal) { this.subtotal = subtotal; return this; }

        public OrderItem build() {
            return new OrderItem(id, order, medicine, medicineName, quantity, unitPrice, subtotal);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public MedicineOrder getOrder() { return order; }
    public void setOrder(MedicineOrder order) { this.order = order; }

    public Medicine getMedicine() { return medicine; }
    public void setMedicine(Medicine medicine) { this.medicine = medicine; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
}
