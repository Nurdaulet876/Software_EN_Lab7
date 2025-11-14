package com.example.labWork7.dto;

import com.example.labWork7.entity.Product;
import lombok.*;

@Getter
@Setter
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
    private String description;

    public static ProductDTO toDto(Product product) {
        if (product == null) return null;
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .build();
    }

    public static Product toEntity(ProductDTO dto) {
        if (dto == null) return null;
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .build();
    }
}