package com.agri.agri_supply.controller;

import com.agri.agri_supply.entity.SalesOrder;
import com.agri.agri_supply.service.SalesOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class SalesOrderController {

    @Autowired
    private SalesOrderService salesOrderService;

    // POST /api/orders - create a new sales order
    @PostMapping
    public ResponseEntity<SalesOrder> create(@RequestBody SalesOrder salesOrder) {
        return ResponseEntity.ok(salesOrderService.save(salesOrder));
    }

    // GET /api/orders - get all orders
    @GetMapping
    public ResponseEntity<List<SalesOrder>> getAll() {
        return ResponseEntity.ok(salesOrderService.getAll());
    }

    // GET /api/orders/1 - get one order by id
    @GetMapping("/{id}")
    public ResponseEntity<SalesOrder> getById(@PathVariable Long id) {
        return ResponseEntity.ok(salesOrderService.getById(id));
    }

    // DELETE /api/orders/1 - delete an order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        salesOrderService.delete(id);
        return ResponseEntity.ok("Order deleted successfully");
    }
}