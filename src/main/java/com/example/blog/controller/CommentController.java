package com.example.blog.controller;

import com.example.blog.dto.CommentRequestDTO;
import com.example.blog.dto.CommentResponseDTO;
import com.example.blog.service.CommentsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentsService commentsService;

    public CommentController(CommentsService commentsService) {
        this.commentsService = commentsService;
    }

    // Get all comments
    @GetMapping
    public List<CommentResponseDTO> getAllComments() {
        return commentsService.getAllComments();
    }



    // Create a new comment
    @PostMapping
    public CommentResponseDTO createComment(@RequestBody CommentRequestDTO requestDTO) {
        return commentsService.createComment(requestDTO);
    }

    @DeleteMapping({"/{id}"})
    public void deleteComment(@PathVariable Long id){
        commentsService.deleteComment(id);
    }


}


