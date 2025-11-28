package com.example.productservice.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Data
public class ProductRequest {
    @NotBlank
    private String name;
    private String category;
    @NotNull
    private Double price;
    @NotNull
    private Integer quantity;
}