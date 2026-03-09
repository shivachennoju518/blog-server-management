package com.example.blog.dto;

import lombok.Data;

@Data
public class CommentResponseDTO {
    private Long id;
    private Long postId;
    private Long userId;
    private String content;
}
