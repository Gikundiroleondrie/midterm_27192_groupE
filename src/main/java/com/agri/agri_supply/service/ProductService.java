package com.agri.agri_supply.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agri.agri_supply.entity.Product;
import com.agri.agri_supply.repository.ProductRepository;

@Service
@Transactional
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Save product after checking for duplicate name
    public Product save(Product product) {
        if (productRepository.existsByNameIgnoreCase(product.getName())) {
            throw new RuntimeException("Product already exists: " + product.getName());
        }
        return productRepository.save(product);
    }

    // Get all products from database
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // Get one product by id or throw error if not found
    public Product getById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    // Update product name, category and price
    public Product update(Long id, Product updatedProduct) {
        Product existing = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        existing.setName(updatedProduct.getName());
        existing.setCategory(updatedProduct.getCategory());
        existing.setUnitPrice(updatedProduct.getUnitPrice());
        return productRepository.save(existing);
    }

    // Sort products by price - direction is "asc" or "desc"
    public List<Product> getSortedByPrice(String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(Sort.Direction.DESC, "unitPrice")
            : Sort.by(Sort.Direction.ASC, "unitPrice");
        return productRepository.findAll(sort);
    }

    // Get products in pages - avoids loading all records at once
    public Page<Product> getPaginated(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        return productRepository.findAll(pageable);
    }

    // Delete product by id
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }
}