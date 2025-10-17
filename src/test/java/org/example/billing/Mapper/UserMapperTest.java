package org.example.billing.Mapper;

import org.example.billing.DTO.UserDTO;
import org.example.billing.Entity.UserEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private final UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    long createdMs = 1_698_000_000_000L;

    UserEntity userEntity = new UserEntity(1L,
            "Anton",
            "Ivanov",
            LocalDate.of(1995, 5, 20),
            "abc@mail.ru",
            LocalDateTime.of(2025, 1, 1, 0, 0),
            LocalDateTime.of(2025, 1, 1, 1, 0),
            Collections.emptyList());

    UserDTO userDTO = new UserDTO(1L,
            "Anton",
            "Ivanov",
            LocalDate.of(1995, 5, 20),
            "abc@mail.ru",
            LocalDateTime.of(2025, 1, 1, 0, 0),
            LocalDateTime.of(2025, 1, 1, 1, 0));


    @Test
    @DisplayName("Entity -> DTO")
    void toDTO() {
        UserDTO result = userMapper.toDTO(userEntity);
        assertEquals(result.getId(), userDTO.getId());
        assertEquals(result.getLastName(), userDTO.getLastName());
        assertEquals(result.getFirstName(), userDTO.getFirstName());
        assertEquals(result.getCreatedAt(), userDTO.getCreatedAt());
        assertEquals(result.getBirthday(), userDTO.getBirthday());
        assertEquals(result.getUpdatedAt(), userDTO.getUpdatedAt());
    }

    @Test
    @DisplayName("DTO -> Entity")
    void toEntity() {
        UserEntity result = userMapper.toEntity(userDTO);
        assertEquals(result.getId(), userEntity.getId());
        assertEquals(result.getLastName(), userEntity.getLastName());
        assertEquals(result.getFirstName(), userEntity.getFirstName());
        assertEquals(result.getCreatedAt(), userEntity.getCreatedAt());
        assertEquals(result.getBirthday(), userEntity.getBirthday());
        assertEquals(result.getUpdatedAt(), userEntity.getUpdatedAt());
    }

}