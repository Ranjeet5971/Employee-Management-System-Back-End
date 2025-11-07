package com.employee.employeemanagement.controller;

import com.employee.employeemanagement.dto.UserDto;
import com.employee.employeemanagement.entity.User;
import com.employee.employeemanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;
    @PostMapping("/register-user")
    public UserDto createUser(@RequestBody User user){
        return userService.saveUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@RequestBody User user){
        String msg=userService.verifyUser(user);
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
}
