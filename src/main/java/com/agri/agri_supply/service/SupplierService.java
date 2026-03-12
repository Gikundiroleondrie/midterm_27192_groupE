package com.agri.agri_supply.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agri.agri_supply.entity.Product;
import com.agri.agri_supply.entity.Supplier;
import com.agri.agri_supply.repository.ProductRepository;
import com.agri.agri_supply.repository.SupplierRepository;

@Service
@Transactional
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private ProductRepository productRepository;

    // Save supplier after checking for duplicate email
    public Supplier save(Supplier supplier) {
        if (supplierRepository.existsByContactEmail(supplier.getContactEmail())) {
            throw new RuntimeException("Email already registered: " + supplier.getContactEmail());
        }
        return supplierRepository.save(supplier);
    }

    // Get all suppliers from database
    public List<Supplier> getAll() {
        return supplierRepository.findAll();
    }

    // Get one supplier by id or throw error if not found
    public Supplier getById(Long id) {
        return supplierRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
    }

    // Update supplier name, email and location
    public Supplier update(Long id, Supplier updatedSupplier) {
        Supplier existing = supplierRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + id));
        existing.setName(updatedSupplier.getName());
        existing.setContactEmail(updatedSupplier.getContactEmail());
        // Update location (village) instead of province
        existing.setLocation(updatedSupplier.getLocation());
        return supplierRepository.save(existing);
    }

    // Assign a product to a supplier - handles Many-to-Many relationship
    public void assignProduct(Long supplierId, Long productId) {
        Supplier supplier = supplierRepository.findById(supplierId)
            .orElseThrow(() -> new RuntimeException("Supplier not found with id: " + supplierId));
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
        // addProduct keeps both sides of the relationship in sync
        supplier.addProduct(product);
        supplierRepository.save(supplier);
    }

    // Get suppliers by province code OR name
    // Traverses location parent chain automatically
    public List<Supplier> getByProvince(String identifier) {
        if (identifier == null || identifier.isBlank()) {
            throw new RuntimeException("Province identifier must not be empty");
        }
        return supplierRepository.findByProvinceCodeOrName(identifier.trim());
    }

    // Delete supplier by id
    public void delete(Long id) {
        if (!supplierRepository.existsById(id)) {
            throw new RuntimeException("Supplier not found with id: " + id);
        }
        supplierRepository.deleteById(id);
    }
}