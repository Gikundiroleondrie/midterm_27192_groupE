package com.agri.agri_supply.controller;

import com.agri.agri_supply.entity.Product;
import com.agri.agri_supply.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // POST /api/products - save a new product
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        return ResponseEntity.ok(productService.save(product));
    }

    // GET /api/products - get all products
    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(productService.getAll());
    }

    // GET /api/products/1 - get one product by id
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    // PUT /api/products/1 - update a product
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(
            @PathVariable Long id,
            @RequestBody Product product) {
        return ResponseEntity.ok(productService.update(id, product));
    }

    // GET /api/products/sorted?direction=asc - sort products by price
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSorted(
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(productService.getSortedByPrice(direction));
    }

    // GET /api/products/paginated?page=0&size=5&sortBy=name - get products in pages
    @GetMapping("/paginated")
    public ResponseEntity<Page<Product>> getPaginated(
            @RequestParam(defaultValue = "0")    int page,
            @RequestParam(defaultValue = "5")    int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        return ResponseEntity.ok(productService.getPaginated(page, size, sortBy));
    }

    // DELETE /api/products/1 - delete a product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}