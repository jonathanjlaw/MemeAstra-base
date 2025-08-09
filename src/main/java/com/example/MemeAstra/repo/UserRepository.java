package com.example.MemeAstra.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.MemeAstra.model.User;



@Repository
public interface UserRepository extends JpaRepository<User, Long> {
  User findByHandle(String handle);
  User findByEmail(String email);
}


