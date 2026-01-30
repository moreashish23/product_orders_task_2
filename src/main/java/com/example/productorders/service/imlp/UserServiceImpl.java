package com.example.productorders.service.imlp;

import com.example.productorders.entity.Role;
import com.example.productorders.entity.User;
import com.example.productorders.exception.ResourceNotFoundException;
import com.example.productorders.repository.RoleRepository;
import com.example.productorders.repository.UserRepository;
import com.example.productorders.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepo;
    @Autowired
    RoleRepository roleRepo;

    @Override
    public User assignRole(Long userId, String roleName) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Role role = roleRepo.findByName(roleName)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        user.getRoles().add(role);
        return userRepo.save(user);
    }
}

