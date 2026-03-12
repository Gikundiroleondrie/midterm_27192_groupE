package com.agri.agri_supply.service;

import com.agri.agri_supply.entity.ShippingDetails;
import com.agri.agri_supply.repository.ShippingDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShippingDetailsService {

    @Autowired
    private ShippingDetailsRepository shippingDetailsRepository;

    public ShippingDetails save(ShippingDetails shipping) {
        return shippingDetailsRepository.save(shipping);
    }

    public List<ShippingDetails> getAll() {
        return shippingDetailsRepository.findAll();
    }

    public ShippingDetails getById(Long id) {
        return shippingDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipping record not found"));
    }

    public ShippingDetails update(Long id, ShippingDetails updated) {
        ShippingDetails existing = getById(id);
        existing.setDeliveryAddress(updated.getDeliveryAddress());
        existing.setExpectedDeliveryDate(updated.getExpectedDeliveryDate());
        existing.setStatus(updated.getStatus());
        return shippingDetailsRepository.save(existing);
    }

    public void delete(Long id) {
        shippingDetailsRepository.deleteById(id);
    }
}