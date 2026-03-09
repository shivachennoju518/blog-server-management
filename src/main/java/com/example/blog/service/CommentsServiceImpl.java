package com.example.blog.service;

import com.example.blog.dto.CommentRequestDTO;
import com.example.blog.dto.CommentResponseDTO;
import com.example.blog.entity.Comment;
import com.example.blog.entity.Posts;
import com.example.blog.entity.User;
import com.example.blog.exception.CommentNotFoundException;
import com.example.blog.exception.PostNotFoundException;
import com.example.blog.exception.UserNotFoundException;
import com.example.blog.mapper.CommentMapper;
import com.example.blog.repository.CommentRepository;
import com.example.blog.repository.PostsRepository;
import com.example.blog.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentsServiceImpl implements CommentsService {

    private final CommentRepository commentRepository;
    private final PostsRepository postsRepository;
    private final UserRepository userRepository;

    public CommentsServiceImpl(CommentRepository commentRepository,
                               PostsRepository postsRepository,
                               UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postsRepository = postsRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<CommentResponseDTO> getAllComments() {
        return commentRepository.findAll()
                .stream()
                .map(CommentMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CommentResponseDTO createComment(CommentRequestDTO requestDTO) {
        // Fetch Post
        Posts post = postsRepository.findById(requestDTO.getPostId())
                .orElseThrow(() -> new PostNotFoundException("Post not found: " + requestDTO.getPostId()));

        // Fetch User
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found: " + requestDTO.getUserId()));

        // Map DTO + Post + User → Comment entity
        Comment comment = CommentMapper.toEntity(requestDTO, post, user);

        // Set the content
//        comment.setContent(requestDTO.getContent());

        // Save comment
        Comment savedComment = commentRepository.save(comment);

        // Map to DTO for response
        return CommentMapper.toDTO(savedComment);
    }
    @Override
    public void deleteComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new CommentNotFoundException("Comment not found: " + id));
        commentRepository.delete(comment);
    }


}


