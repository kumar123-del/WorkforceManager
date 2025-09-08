package com.wipro.WorkforceManager.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
 @Column(name = "emp_code", nullable = false, unique = true, length = 50)
    private String empCode;
 @Column(nullable = false, length = 100)
    private String name;
 @Column(nullable = false, unique = true, length = 100)
    private String email;
    private String role;
    private String department;
    private String location;
 @Column(nullable = false)
    private double salary;


}
