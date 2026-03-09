package com.example.blog.controller;
import com.example.blog.dto.PostsRequestDTO;
import com.example.blog.dto.PostsResponseDTO;
import com.example.blog.service.PostsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostsService postsService;

    public PostController(PostsService postsService){
        this.postsService = postsService;
    }

    @PostMapping
    public PostsResponseDTO createPost(@RequestBody PostsRequestDTO dto){
        return postsService.createPost(dto);
    }

    @GetMapping("/{id}")
    public PostsResponseDTO getPostById(@PathVariable Long id){
        return postsService.getPostById(id);
    }

    @GetMapping
    public List<PostsResponseDTO> getAllPosts() {
        return postsService.getAllPosts();
    }

    @PutMapping("/{id}")
    public PostsResponseDTO updatePost(@PathVariable Long id, @RequestBody PostsRequestDTO dto){
        return postsService.updatePost(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletePost(@PathVariable Long id){
        postsService.deletePost(id);
    }
}