package org.example.billing.Service.impl;

import fixtures.UserDTOFixture;
import org.example.billing.DTO.UserDTO;
import org.example.billing.Entity.UserEntity;
import org.example.billing.Mapper.UserMapper;
import org.example.billing.Repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    UserDTOFixture fixture = new UserDTOFixture();

    @Spy
    UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    @Mock
    UserRepository userRepository;

    UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(userRepository, userMapper);
    }

    @Test
    void CreateUser_success() {
        UserDTO input = fixture.randomUserDTO();
        UserEntity mapped = userMapper.toEntity(input);
        UserDTO mappedBack = input;

        when(userRepository.existsById(input.getId())).thenReturn(false);
        when(userMapper.toEntity(input)).thenReturn(mapped);
        when(userRepository.save(mapped)).thenReturn(mapped);
        when(userMapper.toDTO(mapped)).thenReturn(mappedBack);

        UserDTO result = userService.createUser(mappedBack);

        assertSame(mappedBack, result);
        verify(userRepository).existsById(input.getId());
        verify(userRepository).save(mapped);
        verify(userMapper).toDTO(mapped);
        verify(userMapper,times(2)).toEntity(input);
        verifyNoMoreInteractions(userRepository, userMapper);
    }

    @Test
    void createUser_alreadyExists() {
        UserDTO input = fixture.randomUserDTO();

        when(userRepository.existsById(input.getId())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> userService.createUser(input));
        verify(userRepository).existsById(input.getId());
        verifyNoMoreInteractions(userRepository);
        verifyNoInteractions(userMapper);
    }

    @Test
    void updateUser_success() {
        UserDTO input = fixture.randomUserDTO();
        UserEntity mapped = userMapper.toEntity(input);
        UserDTO mappedBack = input;

        when(userRepository.findById(input.getId())).thenReturn(Optional.of(mapped));
        when(userRepository.save(mapped)).thenReturn(mapped);

        UserDTO result = userService.updateUser(input);

        assertNotNull(result);
        assertEquals(input.getId(), result.getId());

        verify(userRepository).findById(input.getId());
        verify(userRepository).save(mapped);
        verify(userMapper).toDTO(mapped);
        verify(userMapper).toEntity(input);
        verify(userMapper).updateUserFromDTO(input, mapped);
        verifyNoMoreInteractions(userRepository, userMapper);
    }

    @Test
    void updateUser_userNotExists() {
        UserDTO input = fixture.randomUserDTO();

        when(userRepository.findById(input.getId())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> userService.updateUser(input));
        verify(userRepository).findById(input.getId());
        verifyNoMoreInteractions(userRepository);
        verifyNoInteractions(userMapper);
    }

    @Test
    void getUser_success() {
        UserDTO input = fixture.randomUserDTO();
        UserEntity mapped = userMapper.toEntity(input);
        Long id = input.getId();

        when(userRepository.findById(input.getId())).thenReturn(Optional.of(mapped));

        UserDTO result = userService.getUser(id);

        assertNotNull(result);
        assertEquals(input.getId(), result.getId());
        verify(userRepository).findById(id);
        verifyNoMoreInteractions(userRepository);
    }

    @Test
    void getUser_notExists() {
        UserDTO input = fixture.randomUserDTO();

        when(userRepository.findById(input.getId())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> userService.getUser(input.getId()));
        verify(userRepository).findById(input.getId());
        verifyNoMoreInteractions(userRepository);
    }

    @Test
    void getAllUsers_success() {}


    @Test
    void getAllUsersByIds_success() {
            List<UserDTO> input = List.of(fixture.randomUserDTO(), fixture.randomUserDTO());
            List<Long> ids = input.stream().map(UserDTO::getId).collect(Collectors.toList());
            List<UserEntity> entities = userMapper.toEntityList(input);

            when(userRepository.findAllById(ids)).thenReturn(entities);

            List<UserDTO> result = userService.getAllUsersByIds(ids);

            assertNotNull(result);
            assertEquals(input.size(), result.size());
            verify(userRepository).findAllById(ids);
            verify(userMapper).toDTOList(entities);
            verifyNoMoreInteractions(userRepository);
    }

    @Test
    void getAllUsersByIds_emptyOrNullList() {
        assertTrue(userService.getAllUsersByIds(null).isEmpty());
        assertTrue(userService.getAllUsersByIds(Collections.emptyList()).isEmpty());
        verifyNoInteractions(userRepository, userMapper);
    }

    @Test
    void deleteUser_ifPresent() {
        UserDTO input = fixture.randomUserDTO();
        UserEntity mapped = userMapper.toEntity(input);

        when(userRepository.findById(input.getId())).thenReturn(Optional.of(mapped));

        userService.deleteUser(input.getId());

        verify(userRepository).findById(input.getId());
        verify(userRepository).delete(mapped);
        verify(userMapper,times(1)).toEntity(input);
        verifyNoMoreInteractions(userRepository);
    }

    @Test
    void deleteUser_ifAbsent() {
        UserDTO input = fixture.randomUserDTO();

        assertThrows(NoSuchElementException.class, () -> userService.deleteUser(input.getId()));

        verify(userRepository).findById(input.getId());
        verify(userRepository,never()).delete(any());
        verifyNoMoreInteractions(userRepository);
    }
}