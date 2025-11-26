package com.example.labWork7.service;

import com.example.labWork7.dto.TagDTO;
import com.example.labWork7.entity.Tag;
import com.example.labWork7.mappers.TagMapper;
import com.example.labWork7.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository repository;
    private final TagMapper mapper;

    public TagDTO create(TagDTO dto) {
        Tag saved = repository.save(mapper.toEntity(dto));
        return mapper.toDto(saved);
    }

    public List<TagDTO> getAll() {
        return mapper.toDtoList(repository.findAll());
    }

    public TagDTO getById(Long id) {
        Tag tag = repository.findById(id).orElse(null);
        if (tag == null) return null;
        return mapper.toDto(tag);
    }

    public TagDTO update(Long id, TagDTO dto) {

        Tag existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(dto.getName());

        Tag saved = repository.save(existing);
        return mapper.toDto(saved);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
