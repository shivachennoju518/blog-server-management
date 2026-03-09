package com.example.blog.service;
import com.example.blog.dto.UserRequestDTO;
import com.example.blog.dto.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO requestDTO);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(Long id);
    UserResponseDTO updateUser(Long id,UserRequestDTO requestDTO);
    void deleteUser(Long id);
}
