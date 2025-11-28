package com.example.productservice.controller;

import com.example.productservice.dto.ProductRequest;
import com.example.productservice.entity.Product;
import com.example.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @PostMapping
    public Product create(@Valid @RequestBody ProductRequest r) {
        return service.createProduct(r);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return service.getProduct(id);
    }

    @GetMapping
    public Page<Product> getAll(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "price") String sortBy,
                                @RequestParam(defaultValue = "asc") String sortDir, @RequestParam(required = false) String name,
                                @RequestParam(required = false) String category, @RequestParam(required = false) Double minPrice,
                                @RequestParam(required = false) Double maxPrice) {
        return service.getAllProducts(page, size, sortBy, sortDir, name, category, minPrice, maxPrice);
    }

    @PutMapping("/{id}")
    public Product upd(@PathVariable Long id, @Valid @RequestBody ProductRequest r) {
        return service.updateProduct(id, r);
    }

    @DeleteMapping("/{id}")
    public void del(@PathVariable Long id) {
        service.deleteProduct(id);
    }
}