package com.agri.agri_supply.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.agri.agri_supply.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Check if product name already exists before saving
    boolean existsByNameIgnoreCase(String name);

    // Get all products by category e.g "Fertilizer"
    List<Product> findByCategory(String category);

    // Get all products with sorting e.g by price ascending or descending
    List<Product> findAll(Sort sort);

    // Get products in pages to avoid loading all records at once
    Page<Product> findAll(Pageable pageable);
}