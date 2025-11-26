package com.example.labWork7.controller;

import com.example.labWork7.dto.TagDTO;
import com.example.labWork7.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService service;

    @PostMapping
    public TagDTO create(@RequestBody TagDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<TagDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TagDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public TagDTO update(@PathVariable Long id, @RequestBody TagDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
