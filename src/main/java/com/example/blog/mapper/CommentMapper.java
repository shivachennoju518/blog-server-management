package com.example.blog.mapper;

import com.example.blog.dto.CommentRequestDTO;
import com.example.blog.dto.CommentResponseDTO;
import com.example.blog.entity.Comment;
import com.example.blog.entity.Posts;
import com.example.blog.entity.User;

public class CommentMapper {

    public static Comment toEntity(CommentRequestDTO dto, Posts post, User user){
        if(dto == null) return null;

        Comment comment = new Comment();
        comment.setPost(post);
        comment.setUser(user);
        comment.setContent(dto.getContent());
        return comment;
    }

    public static CommentResponseDTO toDTO(Comment comment){
        if(comment == null) return null;

        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        if(comment.getPost() != null)
            dto.setPostId(comment.getPost().getId());
        if(comment.getUser() != null)
            dto.setUserId(comment.getUser().getId());
        dto.setContent(comment.getContent());
        return dto;
    }
}