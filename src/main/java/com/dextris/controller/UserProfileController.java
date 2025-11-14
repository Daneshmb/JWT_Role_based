package com.dextris.controller;

import com.dextris.model.Users;
import com.dextris.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/user")
public class UserProfileController {
    @Autowired
    UserRepo userRepo;

    @PreAuthorize("hasAuthority('ROLE_ADMIN','ROLE_USER')")
    @GetMapping("/get/{id}")
    public Users getUser(@PathVariable int id) {
        return userRepo.getById(id);
    }

//    @GetMapping("/admin/profile")
//    public String adminDashboard() {
//        return "Welcome to Admin dashboard ";
//    }
}
