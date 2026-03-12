package com.agri.agri_supply.repository;

import com.agri.agri_supply.entity.InventoryItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    // Get all inventory items for a specific product
    List<InventoryItem> findByProduct_Id(Long productId);

    // Get all inventory items in a specific warehouse
    List<InventoryItem> findByWarehouseLocation(String warehouseLocation);

    // Check if any inventory record exists for a given product
    boolean existsByProduct_Id(Long productId);

    // Get inventory items in pages to improve performance
    Page<InventoryItem> findAll(Pageable pageable);
}