package com.dextris.controller;

import com.dextris.model.Users;
import com.dextris.repository.UserRepo;
import com.dextris.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/admin")
public class AdminController {

    @Autowired
    AdminService adminService;

    @Autowired
    UserRepo userRepo;

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/getAll")
    public List<Users> getAllUsers(){
       return userRepo.findAll();
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PutMapping("/update/{id}")
    public Users updateUser(@PathVariable int id,@RequestBody Users user){
        return adminService.updateUser(id,user);
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        String message = adminService.deleteUser(id);
        return ResponseEntity.ok(message);
    }
}
