package org.example.billing.Mapper;

import org.example.billing.DTO.UserDTO;
import org.example.billing.Entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "bins", ignore = true)
    UserEntity toEntity(UserDTO userDTO);

    UserDTO toDTO(UserEntity userEntity);

    UserEntity updateUserFromDTO(UserDTO userDTO, @MappingTarget UserEntity userEntity);

    List<UserEntity> toEntityList(List<UserDTO> userDTOList);

    @Mapping(target = "bins" , ignore = true)
    List<UserDTO> toDTOList(List<UserEntity> userEntityList);
}
