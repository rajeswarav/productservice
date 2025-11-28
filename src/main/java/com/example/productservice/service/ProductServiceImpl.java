package com.example.productservice.service;

import com.example.productservice.dto.ProductRequest;
import com.example.productservice.entity.Product;
import com.example.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import jakarta.persistence.criteria.Predicate;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;

    public Product createProduct(ProductRequest r) {
        Product p = Product.builder().name(r.getName()).category(r.getCategory())
                .price(r.getPrice()).quantity(r.getQuantity()).build();
        return repo.save(p);
    }

    public Product getProduct(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public Page<Product> getAllProducts(int page, int size, String sortBy, String sortDir,
                                        String name, String category, Double minPrice, Double maxPrice) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return repo.findAll((root, q, cb) -> {
            List<Predicate> preds = new ArrayList<>();
            if (name != null) preds.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            if (category != null) preds.add(cb.equal(root.get("category"), category));
            if (minPrice != null) preds.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            if (maxPrice != null) preds.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            return cb.and(preds.toArray(new Predicate[0]));
        }, pageable);
    }

    public Product updateProduct(Long id, ProductRequest r) {
        Product p = getProduct(id);
        p.setName(r.getName());
        p.setCategory(r.getCategory());
        p.setPrice(r.getPrice());
        p.setQuantity(r.getQuantity());
        return repo.save(p);
    }

    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}