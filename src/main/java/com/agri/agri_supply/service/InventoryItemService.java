package com.agri.agri_supply.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agri.agri_supply.entity.InventoryItem;
import com.agri.agri_supply.repository.InventoryItemRepository;

@Service
public class InventoryItemService {

    @Autowired
    private InventoryItemRepository inventoryItemRepository;

    public InventoryItem save(InventoryItem item) {
        return inventoryItemRepository.save(item);
    }

    public List<InventoryItem> getAll() {
        return inventoryItemRepository.findAll();
    }

    public InventoryItem getById(Long id) {
        return inventoryItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory item not found"));
    }

    public void delete(Long id) {
        inventoryItemRepository.deleteById(id);
    }
}