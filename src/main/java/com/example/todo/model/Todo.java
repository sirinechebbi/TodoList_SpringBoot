package com.example.todo.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import com.example.todo.model.User;
@Entity
@Table(name = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private boolean termine = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priorite priorite = Priorite.NORMALE;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime creeLe;

    @UpdateTimestamp
    private LocalDateTime modifieLe;

    public enum Priorite {
        BASSE, NORMALE, HAUTE
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    public Todo() {}

    public Todo(Long id, String titre, String description, boolean termine,
                Priorite priorite, LocalDateTime creeLe, LocalDateTime modifieLe) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.termine = termine;
        this.priorite = priorite;
        this.creeLe = creeLe;
        this.modifieLe = modifieLe;
    }

    // ── Getters & Setters ──────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isTermine() { return termine; }
    public void setTermine(boolean termine) { this.termine = termine; }

    public Priorite getPriorite() { return priorite; }
    public void setPriorite(Priorite priorite) { this.priorite = priorite; }

    public LocalDateTime getCreeLe() { return creeLe; }
    public void setCreeLe(LocalDateTime creeLe) { this.creeLe = creeLe; }

    public LocalDateTime getModifieLe() { return modifieLe; }
    public void setModifieLe(LocalDateTime modifieLe) { this.modifieLe = modifieLe; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
}