package com.example.productorders.controller.superadmin;

import com.example.productorders.entity.User;
import com.example.productorders.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/super-admin/users")
@PreAuthorize("hasRole('SUPER_ADMIN')")
public class UserManagementController {

    @Autowired
    private UserService userService;

    @PutMapping("/{userId}/role")
    public User assignRole(
            @PathVariable Long userId,
            @RequestParam String roleName) {

        return userService.assignRole(userId, roleName);
    }
}

