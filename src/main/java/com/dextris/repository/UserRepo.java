package com.dextris.repository;

import com.dextris.model.Users;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepo extends JpaRepository<Users,Integer> {

//    @Query(" select s from Users s where s.userName =: username ")
//    Users findByUserName(String username);
      Users findByUserName(String userName);

    @Modifying
    @Transactional
    @Query("DELETE FROM Users d WHERE d.id = :id")
    int deleteUserById(@Param("id") int id);

}
