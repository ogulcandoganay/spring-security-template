package com.ogulcan.notely.repository;

import com.ogulcan.notely.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    // Check if a user already exists by username or email
    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);
}
