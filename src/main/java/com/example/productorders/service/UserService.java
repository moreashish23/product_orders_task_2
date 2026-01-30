package com.example.productorders.service;

import com.example.productorders.entity.User;

public interface UserService {

    User assignRole(Long userId, String roleName);
}

