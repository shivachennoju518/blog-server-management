package com.example.blog.mapper;
import com.example.blog.dto.UserRequestDTO;
import com.example.blog.dto.UserResponseDTO;
import com.example.blog.entity.User;

public class UserMapper {

    public static User toEntity(UserRequestDTO dto) {
        if(dto == null) return null;

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(User.Role.USER); // default role
        return user;
    }

    public static UserResponseDTO toDTO(User user) {
        if(user == null) return null;

        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole().name());
        return dto;
    }
}
