package com.example.blog.dto;

import lombok.Data;

@Data
public class PostsResponseDTO {
    private Long id;
    private String title;
    private String content;
    private String status;
    private Long userId;
    private Long categoryId;
}
