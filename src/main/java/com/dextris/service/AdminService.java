package com.dextris.service;

import com.dextris.model.Users;

public interface AdminService {
    Users updateUser(int id, Users user);

    String deleteUser(int id);
}
