package com.example.eventsappbackend.repository;

import com.example.eventsappbackend.model.User;

import java.util.List;
import java.util.Optional;

public interface IUserRepository {
    List<User> getAll();
    Optional<User>  getUserById(String id);
    Optional<User>  getUserByUid(String uid);
    Optional<User> getUserByEmail(String email);
    Optional<User> addUser(User newUser);
    Optional<User> updateUser(User user);
    Boolean usernameExist(String username);
}
