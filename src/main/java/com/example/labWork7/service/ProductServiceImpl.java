package com.example.labWork7.service;

import com.example.labWork7.dto.ProductDTO;
import com.example.labWork7.entity.Category;
import com.example.labWork7.entity.Product;
import com.example.labWork7.entity.Tag;
import com.example.labWork7.mappers.ProductMapper;
import com.example.labWork7.repository.CategoryRepository;
import com.example.labWork7.repository.ProductRepository;
import com.example.labWork7.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final ProductMapper mapper;

    @Override
    public ProductDTO create(ProductDTO dto) {
        Product product = mapper.toEntity(dto);
        applyRelations(product, dto);
        Product saved = productRepository.save(product);
        ProductDTO result = mapper.toDto(saved);
        result.setTagIds(getTagIds(saved));

        return result;
    }

    @Override
    public List<ProductDTO> getAll() {
        List<Product> products = productRepository.findAll();
        List<ProductDTO> result = mapper.toDtoList(products);

        for (int i = 0; i < result.size(); i++) {
            Product prod = products.get(i);
            ProductDTO dto = result.get(i);
            dto.setTagIds(getTagIds(prod));
        }
        return result;
    }

    @Override
    public ProductDTO getById(Long id) {

        Product product = productRepository.findById(id).orElse(null);
        if (product == null) return null;

        ProductDTO dto = mapper.toDto(product);
        dto.setTagIds(getTagIds(product));

        return dto;
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {

        Product existing = productRepository.findById(id).orElse(null);
        if (existing == null) return null;

        Product product = mapper.toEntity(dto);
        product.setId(id);

        applyRelations(product, dto);

        Product saved = productRepository.save(product);
        ProductDTO result = mapper.toDto(saved);

        result.setTagIds(getTagIds(saved));

        return result;
    }

    @Override
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    private void applyRelations(Product product, ProductDTO dto) {
        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            product.setCategory(category);
        }

        if (dto.getTagIds() != null) {
            Set<Tag> tags = new HashSet<Tag>();

            for (Long tagId : dto.getTagIds()) {
                Tag tag = tagRepository.findById(tagId).orElse(null);
                if (tag != null) {
                    tags.add(tag);
                }
            }
            product.setTags(tags);
        }
    }

    private List<Long> getTagIds(Product product) {
        List<Long> ids = new ArrayList<>();

        if (product.getTags() != null) {
            for (Tag t : product.getTags()) {
                ids.add(t.getId());
            }
        }
        return ids;
    }
}
