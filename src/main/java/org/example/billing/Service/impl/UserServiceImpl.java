package org.example.billing.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.billing.DTO.UserDTO;
import org.example.billing.Entity.UserEntity;
import org.example.billing.Mapper.UserMapper;
import org.example.billing.Repository.UserRepository;
import org.example.billing.Service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserDTO createUser(UserDTO userDTO) {
        if (userRepository.existsById(userDTO.getId())) {
            throw new IllegalArgumentException("User with id " + userDTO.getId() + " already exists");
        }
        UserEntity userEntity = userMapper.toEntity(userDTO);
        userRepository.save(userEntity);

        return userMapper.toDTO(userEntity);
    }

    @Override
    @Transactional
    public UserDTO updateUser(UserDTO userDTO) {
        UserEntity userEntity = userRepository.findById(userDTO.getId())
                .orElseThrow(() -> new IllegalArgumentException("User with id " + userDTO.getId() + " does not exist"));
        userMapper.updateUserFromDTO(userDTO, userEntity);
        userRepository.save(userEntity);
        return userMapper.toDTO(userEntity);
    }

    @Override
    public UserDTO getUser(Long id) {
        return userMapper.toDTO(userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User with id " + id + " does not exist")));
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(userMapper::toDTO).toList();
    }

    @Override
    public List<UserDTO> getAllUsersByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return List.of();
        List<UserEntity> userEntities = userRepository.findAllById(ids);
        return userMapper.toDTOList(userEntities);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        userRepository.findById(id).ifPresentOrElse(userRepository::delete, () -> {
            throw new NoSuchElementException("User with id " + id + " does not exist");
        });
    }
}
