package com.example.todo.dto;

import com.example.todo.model.User;
import java.time.LocalDateTime;

public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private LocalDateTime creeLe;
    private int nombreTodos;  

    public static UserResponse from(User user) {
        UserResponse dto = new UserResponse();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setCreeLe(user.getCreeLe());
        dto.setNombreTodos(user.getTodos() != null ? user.getTodos().size() : 0);
        return dto;
    }

    // ── Getters & Setters ──
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDateTime getCreeLe() { return creeLe; }
    public void setCreeLe(LocalDateTime creeLe) { this.creeLe = creeLe; }

    public int getNombreTodos() { return nombreTodos; }
    public void setNombreTodos(int nombreTodos) { this.nombreTodos = nombreTodos; }
}