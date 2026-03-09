package com.example.blog.service;
import com.example.blog.dto.PostsRequestDTO;
import com.example.blog.dto.PostsResponseDTO;
import java.util.List;

public interface PostsService {
PostsResponseDTO createPost(PostsRequestDTO requestDTO);
    List<PostsResponseDTO>getAllPosts();
    PostsResponseDTO getPostById(Long id);
    PostsResponseDTO updatePost(Long id,PostsRequestDTO requestDTO);
    void deletePost(Long id);
}
