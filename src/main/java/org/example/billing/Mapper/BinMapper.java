package org.example.billing.Mapper;

import org.example.billing.DTO.BinDTO;
import org.example.billing.Entity.BinEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface BinMapper {

    BinDTO toBinDTO(BinEntity binEntity);

    @Mapping(target = "items", ignore = true)
    @Mapping(target = "user", ignore = true)
    BinEntity toBinEntity(BinDTO binDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "items", ignore = true)
    void updateBinEntityFromDTO(BinDTO binDTO,@MappingTarget BinEntity binEntity);
}
