package com.example.catchup.service;

import com.example.catchup.domain.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface UserService {
    User findByUsername(String username);

    User insertUser(User user);
    User updateUser(Long id, User user);
    void deleteUser(Long user);

    List<User> getAllUsers();
}
