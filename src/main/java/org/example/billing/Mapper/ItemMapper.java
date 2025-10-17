package org.example.billing.Mapper;

import org.example.billing.DTO.ItemDTO;
import org.example.billing.Entity.ItemEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    ItemDTO toDTO(ItemEntity itemEntity);

    @Mapping(target = "bin", ignore = true)
    @Mapping(target = "itemCategory", ignore = true)
    ItemEntity toEntity(ItemDTO itemDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "bin", ignore = true)
    @Mapping(target = "itemCategory", ignore = true)
    void updateEntityFromDTO(ItemDTO itemDTO,@MappingTarget ItemEntity itemEntity);

    List<ItemEntity> toEntity(List<ItemDTO> itemDTOList);

    List<ItemDTO> toDTO(List<ItemEntity> itemEntityList);
}
