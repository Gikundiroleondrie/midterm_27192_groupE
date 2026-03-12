package com.agri.agri_supply.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

// Stores delivery information linked to a sales order
@Entity
@Table(name = "shipping_details")
public class ShippingDetails {

    @Id
    @Column(name = "shipping_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "delivery_address")
    private String deliveryAddress;

    @Column(name = "expected_delivery_date")
    private LocalDate expectedDeliveryDate;

    // Tracks delivery status e.g "PENDING", "SHIPPED", "DELIVERED"
    @Column(name = "status")
    private String status;

    // Owns the foreign key salesorder_id (One-to-One)
    // unique = true ensures only one shipping record per order
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salesorder_id", unique = true)
    private SalesOrder salesOrder;

    // ── Constructor ───────────────────────────────
    public ShippingDetails() {}

    // ── Getters ───────────────────────────────────
    public Long getId() {
        return this.id;
    }

    public String getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public LocalDate getExpectedDeliveryDate() {
        return this.expectedDeliveryDate;
    }

    public String getStatus() {
        return this.status;
    }

    public SalesOrder getSalesOrder() {
        return this.salesOrder;
    }

    // ── Setters ───────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public void setExpectedDeliveryDate(LocalDate expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSalesOrder(SalesOrder salesOrder) {
        this.salesOrder = salesOrder;
    }
}