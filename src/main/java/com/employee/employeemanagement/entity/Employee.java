package com.employee.employeemanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "employee_details")
public class Employee {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    public Long id;

    @NotBlank(message="First name Required")
    @Column(name="first_name" )
    public String firstName;

    @NotBlank(message="Last Name Required")
    @Column(name="lat_name")
    public String lastName;

    @NotBlank(message="Email field required ")
    @Column(name="email", unique=true)
    public String email;
}
