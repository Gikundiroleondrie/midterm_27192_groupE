package com.agri.agri_supply.service;

import com.agri.agri_supply.entity.SalesOrder;
import com.agri.agri_supply.repository.SalesOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalesOrderService {

    @Autowired
    private SalesOrderRepository salesOrderRepository;

    public SalesOrder save(SalesOrder order) {
        return salesOrderRepository.save(order);
    }

    public List<SalesOrder> getAll() {
        return salesOrderRepository.findAll();
    }

    public SalesOrder getById(Long id) {
        return salesOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public void delete(Long id) {
        salesOrderRepository.deleteById(id);
    }
}