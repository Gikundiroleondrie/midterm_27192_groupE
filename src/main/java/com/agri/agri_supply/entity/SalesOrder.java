package com.agri.agri_supply.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

// Represents a sales transaction for agricultural products
@Entity
@Table(name = "sales_orders")
public class SalesOrder {

    @Id
    @Column(name = "order_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "order_date")
    private LocalDate orderDate;

    // Many orders can be for one product (Many-to-One)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    // One order has exactly one shipping detail (One-to-One)
    // orphanRemoval deletes shipping record when order is deleted
    @OneToOne(mappedBy = "salesOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private ShippingDetails shippingDetails;

    // ── Constructor ───────────────────────────────
    public SalesOrder() {}

    // ── Getters ───────────────────────────────────
    public Long getId() {
        return this.id;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public LocalDate getOrderDate() {
        return this.orderDate;
    }

    public Product getProduct() {
        return this.product;
    }

    public ShippingDetails getShippingDetails() {
        return this.shippingDetails;
    }

    // ── Setters ───────────────────────────────────
    public void setId(Long id) {
        this.id = id;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setShippingDetails(ShippingDetails shippingDetails) {
        this.shippingDetails = shippingDetails;
    }
}