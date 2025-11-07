package com.employee.employeemanagement.service;

import com.employee.employeemanagement.dto.EmployeeDto;
import com.employee.employeemanagement.entity.Employee;
import com.employee.employeemanagement.exception.ResourceNotFoundException;
import com.employee.employeemanagement.mapper.EmployeeMapper;
import com.employee.employeemanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final EmployeeMapper employeeMapper;

    public List<EmployeeDto> getAllEmployees(){
        List<Employee> allEmployee = employeeRepository.findAll();
        List<EmployeeDto> everyEmployee = allEmployee.stream()
                .map(employee -> employeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
        return everyEmployee;
    }


    public EmployeeDto addEmployee(EmployeeDto employeeDto){
        Employee savedEmployee = employeeMapper.mapToEmployee(employeeDto);
        employeeRepository.save(savedEmployee);
        return employeeMapper.mapToEmployeeDto(savedEmployee);
    }

    public EmployeeDto getEmployeeById(Long employeeId) {
//        Employee employeeById = employeeRepository.findEmployeeById(employeeId);
        Employee employeeById = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee from this id doesn't present in the database"));
        return employeeMapper.mapToEmployeeDto(employeeById);

    }
    public ResponseEntity<EmployeeDto> updateEmployee(EmployeeDto employeeDto, Long id){
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee Not Found"));

        if(employee !=null){
            employee.setFirstName(employeeDto.getFirstName());
            employee.setLastName(employeeDto.getLastName());
            employee.setEmail(employeeDto.getEmail());
            Employee savedUpdatedEmployee = employeeRepository.save(employee);
            EmployeeDto employeeDto1 = employeeMapper.mapToEmployeeDto(savedUpdatedEmployee);
            return new ResponseEntity<>(employeeDto1, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public void deleteById(Long id){
        employeeRepository.deleteById(id);
    }
}
