package com.example.catchup.repository;

import com.example.catchup.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    User findById(long id);
    void deleteById(Long id);

    Optional<User> findByEmail(String email);

}
