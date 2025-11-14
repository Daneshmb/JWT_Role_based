package com.dextris.controller;


import com.dextris.model.Users;
import com.dextris.repository.UserRepo;
import com.dextris.service.UsersService;
import com.dextris.utility.JwtRequest;
import com.dextris.utility.JwtResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

//@CrossOrigin
@RestController
@RequestMapping("/v1/security")
public class UsersController {

    @Autowired
    UsersService userService;

    @Autowired
    UserRepo userRepo;

    @PreAuthorize("hasAuthority('ROLE_ADMIN','ROLE_USER')")
    @GetMapping("/user/welcome")
    public String hello() {
        return "welcome to Spring_Security";
    }

    @PostMapping("/register")
    public Users register(@RequestBody Users user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody JwtRequest user) {

        Users dbUser = userRepo.findByUserName(user.getUserName());
        user.setRole(dbUser.getRole());
        String token = userService.verify(user);
        return new JwtResponse(dbUser.getUserName(), dbUser.getRole().name(), token);
    }
}

