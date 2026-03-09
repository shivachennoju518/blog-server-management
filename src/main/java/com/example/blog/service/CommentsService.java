package com.example.blog.service;

import com.example.blog.dto.CommentRequestDTO;
import com.example.blog.dto.CommentResponseDTO;
import com.example.blog.entity.Comment;

import java.util.List;

public interface CommentsService {
    List<CommentResponseDTO> getAllComments();

    CommentResponseDTO createComment(CommentRequestDTO requestDTO);
    void deleteComment(Long id);
}
;