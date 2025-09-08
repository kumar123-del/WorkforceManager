package com.wipro.WorkforceManager.service;

import com.wipro.WorkforceManager.model.Employee;
import com.wipro.WorkforceManager.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    public Employee getEmployee(int id) {
        return repo.findById(id).orElse(null);
    }

    public List<Employee> search(String keyword) {
        return repo.findByNameContainingOrEmailContainingOrRoleContainingOrLocationContainingOrDepartmentContaining(
                keyword, keyword, keyword, keyword, keyword
        );
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Employee addEmployee(Employee employee) {
        return repo.save(employee);
    }

    public Employee updateEmployee(int id, Employee employee) {
        Optional<Employee> existing = repo.findById(id);
        if (existing.isPresent()) {
            Employee emp = existing.get();
            emp.setEmpCode(employee.getEmpCode());
            emp.setName(employee.getName());
            emp.setEmail(employee.getEmail());
            emp.setRole(employee.getRole());
            emp.setDepartment(employee.getDepartment());
            emp.setLocation(employee.getLocation());
            emp.setSalary(employee.getSalary());
            return repo.save(emp);
        }
        return null; // handled in controller as 404
    }

    public void deleteEmployee(int id) {
        repo.deleteById(id);
    }
}
