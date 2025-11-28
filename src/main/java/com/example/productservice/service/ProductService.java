package com.example.productservice.service;

import com.example.productservice.dto.ProductRequest;
import com.example.productservice.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {
    Product createProduct(ProductRequest req);

    Product getProduct(Long id);

    Page<Product> getAllProducts(int page, int size, String sortBy, String sortDir,
                                 String name, String category, Double minPrice, Double maxPrice);

    Product updateProduct(Long id, ProductRequest req);

    void deleteProduct(Long id);
}