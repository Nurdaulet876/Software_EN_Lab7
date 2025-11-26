package com.example.labWork7.mappers;

import com.example.labWork7.dto.ProductDTO;
import com.example.labWork7.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.id", target = "categoryId")
    @Mapping(target = "tagIds", ignore = true)
    ProductDTO toDto(Product entity);

    @Mapping(target = "category", ignore = true)
    @Mapping(target = "tags", ignore = true)
    Product toEntity(ProductDTO dto);

    List<ProductDTO> toDtoList(List<Product> list);
}
