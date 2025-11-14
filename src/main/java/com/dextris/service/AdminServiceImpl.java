package com.dextris.service;

import com.dextris.model.Users;
import com.dextris.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService{

    private BCryptPasswordEncoder bCryptPasswordEncoder =new BCryptPasswordEncoder(12);

    @Autowired
    UserRepo userRepo;

    @Override
    public Users updateUser(int id, Users user) {
        Users userDetail=userRepo.getReferenceById(id);
        userDetail.setUserName(user.getUserName());
        userDetail.setRole(user.getRole());
        userDetail.setEmail(user.getEmail());
        userDetail.setPassword(
                Optional.ofNullable(user.getPassword())
                        .map(bCryptPasswordEncoder::encode)
                        .orElse(userDetail.getPassword())
        );
        return userRepo.save(userDetail);
    }

    @Override
    public String deleteUser(int id) {
        int deletedCount = userRepo.deleteUserById(id);
        return deletedCount > 0 ? "User deleted successfully!" : "User not found!"; //ternarry operator
    }
}
