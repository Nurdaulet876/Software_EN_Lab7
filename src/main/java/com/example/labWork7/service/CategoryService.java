package com.example.labWork7.service;

import com.example.labWork7.dto.CategoryDTO;
import com.example.labWork7.entity.Category;
import com.example.labWork7.mappers.CategoryMapper;
import com.example.labWork7.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    public CategoryDTO create(CategoryDTO dto) {
        Category saved = repository.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    public List<CategoryDTO> getAll() {
        return mapper.toDtoList(repository.findAll());
    }

    public CategoryDTO getById(Long id) {
        Category cat = repository.findById(id).orElse(null);
        if (cat == null) return null;
        return mapper.toDto(cat);
    }

    public CategoryDTO update(Long id, CategoryDTO dto) {

        Category existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(dto.getName());

        Category updated = repository.save(existing);
        return mapper.toDto(updated);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
