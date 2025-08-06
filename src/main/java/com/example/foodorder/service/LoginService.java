package com.example.foodorder.service;

import com.example.foodorder.payload.SignupData;


public interface LoginService {
    boolean checkLogin(String username, String password);
    boolean addUser(SignupData data);
}
