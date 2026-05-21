package com.example.todo.service;

import com.example.todo.dto.TodoRequest;
import com.example.todo.dto.TodoResponse;
import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Récupérer toutes les tâches
    public List<TodoResponse> getToutesLesTaches() {
        return todoRepository.findAll()
                .stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }

    // Récupérer une tâche par ID
    public TodoResponse getTacheParId(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        return TodoResponse.from(todo);
    }

    // Créer une nouvelle tâche
    public TodoResponse creerTache(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitre(request.getTitre());
        todo.setDescription(request.getDescription());
        todo.setTermine(request.isTermine());
        todo.setPriorite(request.getPriorite());
        return TodoResponse.from(todoRepository.save(todo));
    }

    // Mettre à jour une tâche existante
    public TodoResponse mettreAJourTache(Long id, TodoRequest request) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));

        todo.setTitre(request.getTitre());
        todo.setDescription(request.getDescription());
        todo.setTermine(request.isTermine());
        todo.setPriorite(request.getPriorite());

        return TodoResponse.from(todoRepository.save(todo));
    }

    // Marquer une tâche comme terminée
    public TodoResponse marquerTerminee(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        todo.setTermine(true);
        return TodoResponse.from(todoRepository.save(todo));
    }

    // Supprimer une tâche
    public void supprimerTache(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new TodoNotFoundException(id);
        }
        todoRepository.deleteById(id);
    }

    // Filtrer par statut
    public List<TodoResponse> getTachesParStatut(boolean termine) {
        return todoRepository.findByTermine(termine)
                .stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }

    // Filtrer par priorité
    public List<TodoResponse> getTachesParPriorite(Todo.Priorite priorite) {
        return todoRepository.findByPriorite(priorite)
                .stream()
                .map(TodoResponse::from)
                .collect(Collectors.toList());
    }
}