package com.wipro.WorkforceManager.repo;

import com.wipro.WorkforceManager.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {


    List<Employee> findByNameContainingOrEmailContainingOrRoleContainingOrLocationContainingOrDepartmentContaining(
            String name, String email, String role, String location, String department
    );

}
