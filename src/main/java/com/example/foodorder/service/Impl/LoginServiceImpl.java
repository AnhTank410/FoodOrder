package com.example.foodorder.service.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.foodorder.entities.Role;
import com.example.foodorder.entities.RoleName;
import com.example.foodorder.entities.Users;
import com.example.foodorder.payload.SignupData;
import com.example.foodorder.repository.RoleRepository;
import com.example.foodorder.repository.UserRepository;
import com.example.foodorder.service.LoginService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public boolean checkLogin(String email, String password) {
        Users user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return passwordEncoder.matches(password, user.getPassword()) && user.isIscheck();
    }

    @Override
    public boolean addUser(SignupData data) {
        Users users = new Users();
        users.setEmail(data.getUsername());
        users.setPassword(passwordEncoder.encode(data.getPassword()));
        List<Role> roles = new ArrayList<>();
        for (String name : data.getRoles()){
            roles.add(roleRepository.findByRoleName(RoleName.valueOf(name.toUpperCase())));
        }
        users.setRoles(roles);
        users.setIscheck(false);

        userRepository.save(users);
        try {
            userRepository.save(users);
            return true;
        }catch (Exception e){
            log.error("Error saving user: {}", e.getMessage(), e);
        }
        return false;
    }
}
