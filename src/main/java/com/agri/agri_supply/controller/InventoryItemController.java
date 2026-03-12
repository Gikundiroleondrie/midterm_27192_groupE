package com.agri.agri_supply.controller;

import com.agri.agri_supply.entity.InventoryItem;
import com.agri.agri_supply.service.InventoryItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryItemController {

    @Autowired
    private InventoryItemService inventoryItemService;

    // POST /api/inventory - add new inventory item
    @PostMapping
    public ResponseEntity<InventoryItem> create(@RequestBody InventoryItem inventoryItem) {
        return ResponseEntity.ok(inventoryItemService.save(inventoryItem));
    }

    // GET /api/inventory - get all inventory items
    @GetMapping
    public ResponseEntity<List<InventoryItem>> getAll() {
        return ResponseEntity.ok(inventoryItemService.getAll());
    }

    // GET /api/inventory/1 - get one item by id
    @GetMapping("/{id}")
    public ResponseEntity<InventoryItem> getById(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryItemService.getById(id));
    }

    // DELETE /api/inventory/1 - delete an inventory item
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        inventoryItemService.delete(id);
        return ResponseEntity.ok("Inventory item deleted successfully");
    }
}