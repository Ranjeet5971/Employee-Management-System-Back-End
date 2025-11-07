package com.employee.employeemanagement.controller;

import com.employee.employeemanagement.dto.EmployeeDto;
import com.employee.employeemanagement.entity.Employee;
import com.employee.employeemanagement.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@CrossOrigin("*")
@RestController
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/show-all-employee")
    public ResponseEntity<List<EmployeeDto>>  showAllEmployees(){
        List<EmployeeDto>allEmployee=employeeService.getAllEmployees();
        return new ResponseEntity<>(allEmployee,HttpStatus.OK);
    }

    @GetMapping("/get-employee/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployeeeById(@PathVariable Long employeeId){
        EmployeeDto employeeById = employeeService.getEmployeeById(employeeId);
        return new ResponseEntity<>(employeeById,HttpStatus.OK);
    }

    @PostMapping("/add-employee")
    public ResponseEntity<EmployeeDto> addEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmployee = employeeService.addEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@RequestBody EmployeeDto employeeDto,@PathVariable Long id){
        return employeeService.updateEmployee(employeeDto,id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable Long id){
        employeeService.deleteById(id);
        return "employee deleted";
    }

}
