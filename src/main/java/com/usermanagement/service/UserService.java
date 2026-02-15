package com.usermanagement.service;

import com.usermanagement.dto.UserDTO;
import com.usermanagement.dto.CreateUserDTO;
import com.usermanagement.dto.UpdateUserDTO;
import java.util.List;

public interface UserService {
    UserDTO createUser(CreateUserDTO createUserDTO);
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    UserDTO updateUser(Long id, UpdateUserDTO updateUserDTO);
    void deleteUser(Long id);
}
