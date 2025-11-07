package com.employee.employeemanagement.service;

import com.employee.employeemanagement.dto.UserDto;
import com.employee.employeemanagement.entity.User;
import com.employee.employeemanagement.mapper.UserToDto;
import com.employee.employeemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    JwtUtils jwtUtils;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserToDto userToDto;

    public UserDto saveUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return userToDto.mapUserToDto(user);
    }

    public String verifyUser(User user) {
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword())
        );

        if(authentication.isAuthenticated()){
            return jwtUtils.generateToken(user.getUserName());
        }
        else{
            return "fail";
        }

    }
}
