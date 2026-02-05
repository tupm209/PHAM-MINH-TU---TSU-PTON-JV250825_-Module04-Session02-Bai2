package com.example.md04ss02.repository;

import com.example.md04ss02.model.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {
    private final List<Employee> employees = new ArrayList<>();

    public EmployeeRepository(){
        employees.add(new Employee(1, "Nguyen Van A", "a@gmail.com", "IT"));
        employees.add(new Employee(2, "Tran Thi B", "b@gmail.com", "HR"));
    }

    public List<Employee> findAll(){
        return this.employees;
    }

    public Optional<Employee> findEmployeeById(Integer id){
       return employees.stream().
                filter(employee -> employee.getId().equals(id))
                .findFirst();
    }

    public void save(Employee employee){
        employees.add(employee);
    }

    public void updateEmployee(Integer id, Employee newEmployee){
        findEmployeeById(id).ifPresent(employee ->{
            employee.setFullName(newEmployee.getFullName());
            employee.setEmail(newEmployee.getEmail());
            employee.setDepartment(newEmployee.getDepartment());
        });
    }

    public boolean deleteEmployee(Integer id){
        return employees.removeIf(employee -> employee.getId().equals(id));
    }
}
