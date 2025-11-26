package com.example.labWork7.mappers;

import com.example.labWork7.dto.TagDTO;
import com.example.labWork7.entity.Tag;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface TagMapper {

    TagDTO toDto(Tag entity);
    Tag toEntity(TagDTO dto);
    List<TagDTO> toDtoList(List<Tag> list);
}
