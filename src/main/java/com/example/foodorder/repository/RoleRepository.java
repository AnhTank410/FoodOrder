package com.example.foodorder.repository;

import com.example.foodorder.entities.Role;
import com.example.foodorder.entities.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Integer> {
    Role findByRoleName(RoleName roleName);
}
