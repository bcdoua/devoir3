package com.douaa.accessoires.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.douaa.accessoires.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}