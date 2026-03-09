package com.example.blog.mapper;

import com.example.blog.dto.PostsRequestDTO;
import com.example.blog.dto.PostsResponseDTO;
import com.example.blog.entity.Category;
import com.example.blog.entity.Posts;
import com.example.blog.entity.User;

public class PostsMapper {

    public static Posts toEntity(PostsRequestDTO dto, User user, Category category){
        if(dto == null) return null;

        Posts post = new Posts();
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        post.setStatus(Posts.Status.valueOf(dto.getStatus()));
        post.setUser(user);
        post.setCategory(category);

        return post;
    }

    public static PostsResponseDTO toDTO(Posts post){
        if(post == null) return null;

        PostsResponseDTO dto = new PostsResponseDTO();
        dto.setId(post.getId());
        dto.setTitle(post.getTitle());
        dto.setContent(post.getContent());
        dto.setStatus(post.getStatus().name());

        if(post.getUser() != null)
            dto.setUserId(post.getUser().getId());
        if(post.getCategory() != null)
            dto.setCategoryId(post.getCategory().getId());

        return dto;
    }
}