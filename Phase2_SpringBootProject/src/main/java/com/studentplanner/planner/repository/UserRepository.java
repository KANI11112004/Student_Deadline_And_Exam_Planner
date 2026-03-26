package com.studentplanner.planner.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentplanner.planner.model.User;

public interface UserRepository extends JpaRepository<User,Long>{
    
    boolean existsByEmail(String email);
}
