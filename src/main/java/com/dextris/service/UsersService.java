package com.dextris.service;

import com.dextris.model.Users;
import com.dextris.repository.UserRepo;
import com.dextris.utility.JwtRequest;
import com.dextris.utility.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

    @Autowired
    private UserRepo repo;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtService jwtService;

    private BCryptPasswordEncoder bCryptPasswordEncoder =new BCryptPasswordEncoder(12);

    public Users register(Users user){
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        if(user.getRole()==null){
            user.setRole(Role.ROLE_USER);
        }
        return repo.save(user);
    }

    public String verify(JwtRequest user) {
//        Users dbUser = userRepo.findByUserName(user.getUserName());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword())
        );

        if(authentication.isAuthenticated()) {
            return jwtService.generateToken(user.getUserName(), user.getRole().name());
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }

}
