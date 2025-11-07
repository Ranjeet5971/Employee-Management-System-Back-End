package com.employee.employeemanagement.service;

import com.employee.employeemanagement.dto.UserPrinciple;
import com.employee.employeemanagement.entity.User;
import com.employee.employeemanagement.exception.ResourceNotFoundException;
import com.employee.employeemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            User user=userRepository.findByUserName(username);

            if(user==null){
                System.out.println("User not found");
                throw new UsernameNotFoundException("User not found");
            }

         return new UserPrinciple(user);

    }
}
