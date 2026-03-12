package com.agri.agri_supply.entity;

import jakarta.persistence.*;
import java.util.*;

// One table stores all levels: Province, District, Sector, Cell, Village
@Entity
@Table(name = "locations")
public class Location {

    @Id
    @Column(name = "location_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false)
    private String code;

    @Column(name = "name", nullable = false)
    private String name;

    // Level tells us what this location is
    // PROVINCE, DISTRICT, SECTOR, CELL, VILLAGE
    @Column(name = "level", nullable = false)
    private String level;

    // Each location points to its parent
    // Province → parent is null
    // District → parent is Province
    // Sector   → parent is District
    // Cell     → parent is Sector
    // Village  → parent is Cell
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Location parent;

    // One location has many children
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Location> children = new ArrayList<>();

    // Suppliers linked to this location (only villages will have suppliers)
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Supplier> suppliers = new ArrayList<>();

    // ── Constructor ───────────────────────────────
    public Location() {}

    // ── Getters ───────────────────────────────────
    public Long getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public String getLevel() {
        return this.level;
    }

    public Location getParent() {
        return this.parent;
    }

    public List<Location> getChildren() {
        return this.children;
    }

    public List<Supplier> getSuppliers() {
        return this.suppliers;
    }

    // ── Setters ───────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setParent(Location parent) {
        this.parent = parent;
    }

    public void setChildren(List<Location> children) {
        this.children = children;
    }

    public void setSuppliers(List<Supplier> suppliers) {
        this.suppliers = suppliers;
    }
}