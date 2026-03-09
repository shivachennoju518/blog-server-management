package com.example.blog.dto;

import lombok.Data;

@Data
public class PostsRequestDTO {
    private String title;
    private String content;
    private String status;
    private Long userId;
    private Long categoryId;

}
