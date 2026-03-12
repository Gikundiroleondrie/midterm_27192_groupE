package com.agri.agri_supply.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Tracks stock levels of products across warehouses
@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    @Column(name = "inventory_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Number of units available in stock
    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "warehouse_location")
    private String warehouseLocation;

    @Column(name = "received_date")
    private LocalDate receivedDate;

    // Many inventory items belong to one product (Many-to-One)
    // product_id is the foreign key stored in this table
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // ── Constructor ───────────────────────────────
    public InventoryItem() {}

    // ── Getters ───────────────────────────────────
    public Long getId() {
        return this.id;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public String getWarehouseLocation() {
        return this.warehouseLocation;
    }

    public LocalDate getReceivedDate() {
        return this.receivedDate;
    }

    public Product getProduct() {
        return this.product;
    }

    // ── Setters ───────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    public void setReceivedDate(LocalDate receivedDate) {
        this.receivedDate = receivedDate;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}