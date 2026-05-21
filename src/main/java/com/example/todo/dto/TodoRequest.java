package com.example.todo.dto;

import com.example.todo.model.Todo;
import jakarta.validation.constraints.NotBlank;

public class TodoRequest {

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    private String description;
    private boolean termine = false;
    private Todo.Priorite priorite = Todo.Priorite.NORMALE;

    // ── Getters & Setters ──────────────────────
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isTermine() { return termine; }
    public void setTermine(boolean termine) { this.termine = termine; }

    public Todo.Priorite getPriorite() { return priorite; }
    public void setPriorite(Todo.Priorite priorite) { this.priorite = priorite; }
}