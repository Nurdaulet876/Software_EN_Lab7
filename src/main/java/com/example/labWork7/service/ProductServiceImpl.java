package com.example.labWork7.service;

import com.example.labWork7.dto.ProductDTO;
import com.example.labWork7.entity.Product;
import com.example.labWork7.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public ProductDTO create(ProductDTO dto) {
        Product saved = repository.save(ProductDTO.toEntity(dto));
        return ProductDTO.toDto(saved);
    }

    @Override
    public List<ProductDTO> getAll() {
        List<Product> products = repository.findAll();
        List<ProductDTO> productDTOS = new ArrayList<>();
        for(Product product : products) {
            productDTOS.add(ProductDTO.toDto(product));
        }
        return productDTOS;

    }

    @Override
    public ProductDTO getById(Long id) {
        Product product = repository.findById(id).orElse(null);
        return ProductDTO.toDto(product);
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product existing = repository.findById(id).orElse(null);
        existing.setName(dto.getName());
        existing.setPrice(dto.getPrice());
        existing.setDescription(dto.getDescription());
        Product updated = repository.save(existing);
        return ProductDTO.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

}
