package org.example.billing.Service;

import org.example.billing.DTO.UserDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService{

    UserDTO createUser(UserDTO userDTO);
    UserDTO updateUser(UserDTO userDTO);
    UserDTO getUser(Long id);
    List<UserDTO> getAllUsers();
    List<UserDTO> getAllUsersByIds(List<Long> ids);
    void deleteUser(Long id);
}
