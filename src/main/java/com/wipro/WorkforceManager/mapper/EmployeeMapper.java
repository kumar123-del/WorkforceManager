// EmployeeMapper.java
package com.wipro.WorkforceManager.mapper;

import com.wipro.WorkforceManager.dto.EmployeeRequestDTO;
import com.wipro.WorkforceManager.dto.EmployeeResponseDTO;
import com.wipro.WorkforceManager.model.Employee;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequestDTO dto) {
        return new Employee(0, dto.getEmpCode(), dto.getName(), dto.getEmail(),
                dto.getRole(), dto.getDepartment(), dto.getLocation(), dto.getSalary());
    }

    public static EmployeeResponseDTO toDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setEmpCode(employee.getEmpCode());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setRole(employee.getRole());
        dto.setDepartment(employee.getDepartment());
        dto.setLocation(employee.getLocation());
        dto.setSalary(employee.getSalary());
        return dto;
    }
}
