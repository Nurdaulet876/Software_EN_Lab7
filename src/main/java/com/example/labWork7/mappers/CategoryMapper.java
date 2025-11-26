package com.example.labWork7.mappers;

import com.example.labWork7.dto.CategoryDTO;
import com.example.labWork7.entity.Category;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDTO toDto(Category entity);
    Category toEntity(CategoryDTO dto);
    List<CategoryDTO> toDtoList(List<Category> list);
}
