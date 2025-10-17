package org.example.billing.Mapper;

import org.example.billing.DTO.ItemCategoryDTO;
import org.example.billing.Entity.ItemCategoryEntity;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class ItemCategoryManualMapper {

    public ItemCategoryDTO toDTO(ItemCategoryEntity entity) {
        if (entity == null) return null;
        ItemCategoryDTO itemCategoryDTO = new ItemCategoryDTO();
        itemCategoryDTO.setId(entity.getId());
        itemCategoryDTO.setCategory(entity.getCategory());
        itemCategoryDTO.setDescription(entity.getDescription());
        return itemCategoryDTO;
    }

    public ItemCategoryEntity toEntity(ItemCategoryDTO dto) {
        if (dto == null) return null;
        ItemCategoryEntity itemCategoryEntity = new ItemCategoryEntity();
        itemCategoryEntity.setId(dto.getId());
        itemCategoryEntity.setCategory(dto.getCategory());
        itemCategoryEntity.setDescription(dto.getDescription());
        return itemCategoryEntity;
    }

    public void updateEntityFromDTO(ItemCategoryDTO dto, ItemCategoryEntity entity) {
        if (dto == null || entity == null) return;
        if (dto.getCategory() != null) entity.setCategory(dto.getCategory());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
    }

    public List<ItemCategoryDTO> toDTOList(List<ItemCategoryEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream()
                .filter(Objects::nonNull)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}
