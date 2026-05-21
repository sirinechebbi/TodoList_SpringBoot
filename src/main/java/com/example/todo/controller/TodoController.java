package com.example.todo.controller;

import com.example.todo.dto.TodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // GET /api/todos — Toutes les tâches
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getToutesLesTaches() {
        return ResponseEntity.ok(todoService.getToutesLesTaches());
    }

    // GET /api/todos/{id} — Une tâche par ID
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTacheParId(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTacheParId(id));
    }

    // GET /api/todos/statut?termine=true — Filtrer par statut
    @GetMapping("/statut")
    public ResponseEntity<List<TodoResponse>> getTachesParStatut(
            @RequestParam boolean termine) {
        return ResponseEntity.ok(todoService.getTachesParStatut(termine));
    }

    // GET /api/todos/priorite?niveau=HAUTE — Filtrer par priorité
    @GetMapping("/priorite")
    public ResponseEntity<List<TodoResponse>> getTachesParPriorite(
            @RequestParam Todo.Priorite niveau) {
        return ResponseEntity.ok(todoService.getTachesParPriorite(niveau));
    }

    // POST /api/todos — Créer une tâche
    @PostMapping
    public ResponseEntity<TodoResponse> creerTache(
            @Valid @RequestBody TodoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(todoService.creerTache(request));
    }

    // PUT /api/todos/{id} — Mettre à jour une tâche
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> mettreAJourTache(
            @PathVariable Long id,
            @Valid @RequestBody TodoRequest request) {
        return ResponseEntity.ok(todoService.mettreAJourTache(id, request));
    }

    // PATCH /api/todos/{id}/terminer — Marquer comme terminée
    @PatchMapping("/{id}/terminer")
    public ResponseEntity<TodoResponse> marquerTerminee(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.marquerTerminee(id));
    }

    // DELETE /api/todos/{id} — Supprimer une tâche
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerTache(@PathVariable Long id) {
        todoService.supprimerTache(id);
        return ResponseEntity.noContent().build();
    }
}