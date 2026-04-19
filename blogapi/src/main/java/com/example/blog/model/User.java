package com.example.blog.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users") // 🔥 ВАЖНО: исправляет ошибку
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
}