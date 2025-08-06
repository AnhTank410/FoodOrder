package com.example.foodorder.repository;

import com.example.foodorder.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users,Integer> {
    Users findById(int id);

    Boolean existsByEmail(String email);

    Optional<Users> findByEmail(String email);
}


