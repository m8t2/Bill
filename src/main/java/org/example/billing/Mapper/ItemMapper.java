package org.example.billing.Mapper;

import org.example.billing.DTO.ItemDTO;
import org.example.billing.Entity.ItemEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "bin.id", target = "bin_id")
    @Mapping(source = "product.id", target = "product_id")
    ItemDTO toDTO(ItemEntity itemEntity);

    @Mapping(source = "bin_id", target = "bin.id")
    @Mapping(source = "product_id", target = "product.id")
    ItemEntity toEntity(ItemDTO itemDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "bin", ignore = true)
    @Mapping(target = "product", ignore = true)
    void updateEntityFromDTO(ItemDTO itemDTO,@MappingTarget ItemEntity itemEntity);

    List<ItemEntity> toEntity(List<ItemDTO> itemDTOList);

    List<ItemDTO> toDTO(List<ItemEntity> itemEntityList);
}
