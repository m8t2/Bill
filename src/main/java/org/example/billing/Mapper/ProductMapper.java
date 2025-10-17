package org.example.billing.Mapper;

import org.example.billing.DTO.ProductDTO;
import org.example.billing.Entity.ProductEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "categoryId", source = "category.id")
    ProductDTO toDTO(ProductEntity productEntity);

    @Mapping(target = "category", ignore = true)
    ProductEntity toEntity(ProductDTO productDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.SET_TO_NULL)
    @Mapping(target = "category", ignore = true)
    void updateEntityFromDto(ProductDTO dto, @MappingTarget ProductEntity entity);

    List<ProductDTO> toDtoList(List<ProductEntity> productEntities);

    List<ProductEntity> toEntityList(List<ProductDTO> productDTOList);
}
