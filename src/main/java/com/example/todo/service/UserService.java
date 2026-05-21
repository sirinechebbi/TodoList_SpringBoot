package com.example.todo.service;

import com.example.todo.dto.UserRequest;
import com.example.todo.dto.UserResponse;
import com.example.todo.exception.TodoNotFoundException;
import com.example.todo.model.User;
import com.example.todo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Récupérer tous les users
    public List<UserResponse> getTousLesUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::from)
                .collect(Collectors.toList());
    }

    // Récupérer un user par ID
    public UserResponse getUserParId(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        return UserResponse.from(user);
    }

    
    public UserResponse creerUser(UserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username déjà utilisé : " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email déjà utilisé : " + request.getEmail());
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); 
        return UserResponse.from(userRepository.save(user));
    }

    // Modifier un user
    public UserResponse mettreAJourUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        return UserResponse.from(userRepository.save(user));
    }

    // Supprimer un user
    public void supprimerUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new TodoNotFoundException(id);
        }
        userRepository.deleteById(id);
    }
}