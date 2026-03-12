package com.agri.agri_supply.controller;

import com.agri.agri_supply.entity.ShippingDetails;
import com.agri.agri_supply.service.ShippingDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/shipping")
public class ShippingDetailsController {

    @Autowired
    private ShippingDetailsService shippingDetailsService;

    // POST /api/shipping - create shipping details for an order
    @PostMapping
    public ResponseEntity<ShippingDetails> create(@RequestBody ShippingDetails shippingDetails) {
        return ResponseEntity.ok(shippingDetailsService.save(shippingDetails));
    }

    // GET /api/shipping - get all shipping records
    @GetMapping
    public ResponseEntity<List<ShippingDetails>> getAll() {
        return ResponseEntity.ok(shippingDetailsService.getAll());
    }

    // GET /api/shipping/1 - get one shipping record by id
    @GetMapping("/{id}")
    public ResponseEntity<ShippingDetails> getById(@PathVariable Long id) {
        return ResponseEntity.ok(shippingDetailsService.getById(id));
    }

    // PUT /api/shipping/1 - update shipping status
    @PutMapping("/{id}")
    public ResponseEntity<ShippingDetails> updateStatus(
            @PathVariable Long id,
            @RequestBody ShippingDetails shippingDetails) {
        return ResponseEntity.ok(shippingDetailsService.update(id, shippingDetails));
    }

    // DELETE /api/shipping/1 - delete a shipping record
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        shippingDetailsService.delete(id);
        return ResponseEntity.ok("Shipping record deleted successfully");
    }
}