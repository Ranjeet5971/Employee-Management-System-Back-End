package com.employee.employeemanagement.mapper;

import com.employee.employeemanagement.dto.UserDto;
import com.employee.employeemanagement.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserToDto {

    public UserDto mapUserToDto(User user){

        return UserDto.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .build();
    }
}
