package com.agri.agri_supply.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.agri.agri_supply.entity.Supplier;
import com.agri.agri_supply.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    // POST /api/suppliers - save a new supplier linked to a village location
    @PostMapping
    public ResponseEntity<Supplier> create(@RequestBody Supplier supplier) {
        return ResponseEntity.ok(supplierService.save(supplier));
    }

    // GET /api/suppliers - get all suppliers
    @GetMapping
    public ResponseEntity<List<Supplier>> getAll() {
        return ResponseEntity.ok(supplierService.getAll());
    }

    // GET /api/suppliers/1 - get one supplier by id
    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getById(@PathVariable Long id) {
        return ResponseEntity.ok(supplierService.getById(id));
    }

    // PUT /api/suppliers/1 - update a supplier
    @PutMapping("/{id}")
    public ResponseEntity<Supplier> update(
            @PathVariable Long id,
            @RequestBody Supplier supplier) {
        return ResponseEntity.ok(supplierService.update(id, supplier));
    }

    // POST /api/suppliers/1/products/1 - assign product to supplier (Many-to-Many)
    @PostMapping("/{supplierId}/products/{productId}")
    public ResponseEntity<String> assignProduct(
            @PathVariable Long supplierId,
            @PathVariable Long productId) {
        supplierService.assignProduct(supplierId, productId);
        return ResponseEntity.ok("Product assigned successfully");
    }

    // GET /api/suppliers/by-province?province=KIG - search by province code or name
    // Works because location chain resolves Village → Cell → Sector → District → Province
    @GetMapping("/by-province")
    public ResponseEntity<List<Supplier>> getByProvince(@RequestParam String province) {
        return ResponseEntity.ok(supplierService.getByProvince(province));
    }

    // DELETE /api/suppliers/1 - delete a supplier
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        supplierService.delete(id);
        return ResponseEntity.ok("Supplier deleted successfully");
    }
}