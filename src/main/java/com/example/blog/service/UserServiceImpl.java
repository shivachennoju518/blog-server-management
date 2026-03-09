package com.example.blog.service;

import com.example.blog.dto.UserRequestDTO;
import com.example.blog.dto.UserResponseDTO;
import com.example.blog.entity.User;
import com.example.blog.exception.UserNotFoundException;
import com.example.blog.repository.UserRepository;
import com.example.blog.mapper.UserMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO dto){
        User user = UserMapper.toEntity(dto);          // DTO -> Entity
        User saved = userRepository.save(user);        // Save entity
        return UserMapper.toDTO(saved);                // Entity -> DTO
    }

    @Override
    public List<UserResponseDTO> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + id));
        return UserMapper.toDTO(user);
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto){
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + id));

        existingUser.setName(dto.getName());
        existingUser.setEmail(dto.getEmail());

        // Only update password if included in request
        if(dto.getPassword() != null) {
            existingUser.setPassword(dto.getPassword());
        }

        User updated = userRepository.save(existingUser);
        return UserMapper.toDTO(updated);
    }

    @Override
    public void deleteUser(Long id){
        if(!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found: " + id);
        }
        userRepository.deleteById(id);
    }
}