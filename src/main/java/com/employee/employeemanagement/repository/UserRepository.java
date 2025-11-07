package com.employee.employeemanagement.repository;

import com.employee.employeemanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    
    User findByUserName(String username);
}
