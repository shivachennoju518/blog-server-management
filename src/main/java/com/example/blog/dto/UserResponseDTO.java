package com.example.blog.dto;

import com.example.blog.entity.User;
import lombok.Data;

@Data
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String role;  //  here use String for enum in dto
}
