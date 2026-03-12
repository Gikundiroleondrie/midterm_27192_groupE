package com.agri.agri_supply.entity;

import jakarta.persistence.*;
import java.util.*;

// Represents agricultural inputs like seeds, fertilizers, pesticides
@Entity
@Table(name = "products")
public class Product {

    @Id
    @Column(name = "product_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    // Groups products e.g "Fertilizer", "Pesticide", "Seed"
    @Column(name = "category")
    private String category;

    @Column(name = "unit_price")
    private Double unitPrice;

    // Inverse side of Many-to-Many - Product does not own the join table
    @ManyToMany(mappedBy = "products")
    private Set<Supplier> suppliers = new HashSet<>();

    // One product has many inventory records (One-to-Many)
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<InventoryItem> inventoryItems = new ArrayList<>();

    // ── Constructor ───────────────────────────────
    public Product() {}

    // ── Getters ───────────────────────────────────
    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public Double getUnitPrice() {
        return this.unitPrice;
    }

    public Set<Supplier> getSuppliers() {
        return this.suppliers;
    }

    public List<InventoryItem> getInventoryItems() {
        return this.inventoryItems;
    }

    // ── Setters ───────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setSuppliers(Set<Supplier> suppliers) {
        this.suppliers = suppliers;
    }

    public void setInventoryItems(List<InventoryItem> inventoryItems) {
        this.inventoryItems = inventoryItems;
    }
}