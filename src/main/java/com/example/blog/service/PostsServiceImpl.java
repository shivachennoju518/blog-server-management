package com.example.blog.service;

import com.example.blog.dto.PostsRequestDTO;
import com.example.blog.dto.PostsResponseDTO;
import com.example.blog.entity.Category;
import com.example.blog.entity.Posts;
import com.example.blog.entity.User;
import com.example.blog.exception.CategoryNotFoundException;
import com.example.blog.exception.PostNotFoundException;
import com.example.blog.exception.UserNotFoundException;
import com.example.blog.mapper.PostsMapper;
import com.example.blog.repository.CategoryRepository;
import com.example.blog.repository.PostsRepository;
import com.example.blog.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostsServiceImpl implements PostsService {

    private final PostsRepository postsRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public PostsServiceImpl(PostsRepository postsRepository,
                            UserRepository userRepository,
                            CategoryRepository categoryRepository) {
        this.postsRepository = postsRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public PostsResponseDTO createPost(PostsRequestDTO requestDTO) {

        // Validate User
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found: " + requestDTO.getUserId()));

        // Validate Category
        Category category = categoryRepository.findById(requestDTO.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found: " + requestDTO.getCategoryId()));

        // Map DTO → Entity
        Posts post = PostsMapper.toEntity(requestDTO, user, category);

        // Save Post
        Posts savedPost = postsRepository.save(post);

        // Map Entity → DTO
        return PostsMapper.toDTO(savedPost);
    }

    @Override
    public List<PostsResponseDTO> getAllPosts() {
        return postsRepository.findAll()
                .stream()
                .map(PostsMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PostsResponseDTO getPostById(Long id) {
        Posts post = postsRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException("Post not found: " + id));

        return PostsMapper.toDTO(post);
    }

    @Override
    public PostsResponseDTO updatePost(Long id, PostsRequestDTO requestDTO) {
        Posts existingPost = postsRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException("Post not found: " + id));

        // Update basic fields
        existingPost.setTitle(requestDTO.getTitle());
        existingPost.setContent(requestDTO.getContent());

        // Optional: update status
        if (requestDTO.getStatus() != null) {
            existingPost.setStatus(Posts.Status.valueOf(requestDTO.getStatus().toUpperCase()));
        }

        // Optional: update Category
        if (requestDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(requestDTO.getCategoryId())
                    .orElseThrow(() -> new CategoryNotFoundException("Category not found: " + requestDTO.getCategoryId()));
            existingPost.setCategory(category);
        }

        // Optional: update User
        if (requestDTO.getUserId() != null) {
            User user = userRepository.findById(requestDTO.getUserId())
                    .orElseThrow(() -> new UserNotFoundException("User not found: " + requestDTO.getUserId()));
            existingPost.setUser(user);
        }

        Posts updatedPost = postsRepository.save(existingPost);

        return PostsMapper.toDTO(updatedPost);
    }

    @Override
    public void deletePost(Long id) {
        Posts post = postsRepository.findById(id)
                .orElseThrow(() -> new PostNotFoundException("Post not found: " + id));

        postsRepository.delete(post);
    }
}