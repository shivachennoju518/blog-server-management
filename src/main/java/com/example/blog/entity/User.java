package com.example.blog.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(unique = true)
    private String email;

    private String  password;
    @Enumerated(EnumType.STRING)

    private Role role;


    @OneToMany(mappedBy="user",cascade=CascadeType.ALL)
    @JsonIgnore
    public List<Posts> post;

    @OneToMany(mappedBy="user",cascade = CascadeType.ALL)
    @JsonIgnore
    public List<Comment> comments;
    public enum Role {
        ADMIN,
        AUTHOR,
        USER
    }

}
