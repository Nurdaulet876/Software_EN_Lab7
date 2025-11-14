package com.example.labWork7.service;

import com.example.labWork7.dto.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO create(ProductDTO dto);
    List<ProductDTO> getAll();
    ProductDTO getById(Long id);
    ProductDTO update(Long id, ProductDTO dto);
    void delete(Long id);
}
