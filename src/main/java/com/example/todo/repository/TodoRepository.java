package com.example.todo.repository;

import com.example.todo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Trouver toutes les tâches terminées ou non
    List<Todo> findByTermine(boolean termine);

    // Trouver par priorité
    List<Todo> findByPriorite(Todo.Priorite priorite);

    // Trouver par titre 
    List<Todo> findByTitreContainingIgnoreCase(String titre);
}
