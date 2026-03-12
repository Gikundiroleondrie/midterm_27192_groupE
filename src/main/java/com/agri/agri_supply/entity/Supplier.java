package com.agri.agri_supply.entity;

import jakarta.persistence.*;
import java.util.*;

// Represents companies or individuals supplying agricultural inputs
@Entity
@Table(name = "suppliers")
public class Supplier {

    @Id
    @Column(name = "supplier_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    // Must be unique - prevents duplicate supplier registrations
    @Column(name = "contact_email", unique = true)
    private String contactEmail;

    // Supplier is linked to a village location only
    // Province is resolved automatically through parent chain
    // Village → Cell → Sector → District → Province
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;

    // Many suppliers supply many products (Many-to-Many)
    // supplier_product is the join table created automatically
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
        name = "supplier_product",
        joinColumns = @JoinColumn(name = "supplier_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Product> products = new HashSet<>();

    // ── Constructor ───────────────────────────────
    public Supplier() {}

    // ── Helper method - keeps both sides of Many-to-Many in sync ──
    public void addProduct(Product product) {
        this.products.add(product);
        product.getSuppliers().add(this);
    }

    // ── Getters ───────────────────────────────────
    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getContactEmail() {
        return this.contactEmail;
    }

    public Location getLocation() {
        return this.location;
    }

    public Set<Product> getProducts() {
        return this.products;
    }

    // ── Setters ───────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public void setProducts(Set<Product> products) {
        this.products = products;
    }
}