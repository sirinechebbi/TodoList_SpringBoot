package com.example.todo.dto;

import com.example.todo.model.Todo;

import java.time.LocalDateTime;

public class TodoResponse {

    private Long id;
    private String titre;
    private String description;
    private boolean termine;
    private Todo.Priorite priorite;
    private LocalDateTime creeLe;
    private LocalDateTime modifieLe;

    public static TodoResponse from(Todo todo) {
        TodoResponse dto = new TodoResponse();
        dto.setId(todo.getId());
        dto.setTitre(todo.getTitre());
        dto.setDescription(todo.getDescription());
        dto.setTermine(todo.isTermine());
        dto.setPriorite(todo.getPriorite());
        dto.setCreeLe(todo.getCreeLe());
        dto.setModifieLe(todo.getModifieLe());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isTermine() { return termine; }
    public void setTermine(boolean termine) { this.termine = termine; }
    public Todo.Priorite getPriorite() { return priorite; }
    public void setPriorite(Todo.Priorite priorite) { this.priorite = priorite; }
    public LocalDateTime getCreeLe() { return creeLe; }
    public void setCreeLe(LocalDateTime creeLe) { this.creeLe = creeLe; }
    public LocalDateTime getModifieLe() { return modifieLe; }
    public void setModifieLe(LocalDateTime modifieLe) { this.modifieLe = modifieLe; }
}