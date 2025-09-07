package com.example.eventsappbackend.service;

import com.example.eventsappbackend.model.User;
import com.example.eventsappbackend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public Optional<User> getUserById(String id) {
        return repo.findById(id);
    }

    public Optional<User> getUserByUid(String uid) {
        return repo.findByUid(uid);
    }

    public Optional<User> getUserByEmail(String email) {
        return repo.findByEmail(email);
    }

    public Optional<User> getUserByUsername(String username) {
        return repo.findByUsername(username);
    }

    public User addUser(User newUser) {
        return repo.save(newUser);
    }

    public Optional<User> updateUser(User updated) {
        if (updated.getId() == null || !repo.existsById(updated.getId())) {
            return Optional.empty();
        }
        return Optional.of(repo.save(updated));
    }

    public boolean usernameExists(String username) {
        return repo.existsByUsernameIgnoreCase(username);
    }
}
