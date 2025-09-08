package com.wipro.WorkforceManager.dto;

import lombok.Data;

@Data
public class EmployeeResponseDTO {
    private int id;
    private String empCode;
    private String name;
    private String email;
    private String role;
    private String department;
    private String location;
    private double salary;
}
