package com.example.md04ss02.service;

import com.example.md04ss02.model.dto.EmployeeFilter;
import com.example.md04ss02.model.entity.Employee;
import com.example.md04ss02.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Optional<Employee> findEmployeeById(Integer id){
        return employeeRepository.findEmployeeById(id);
    }

    public List<Employee> searchEmployeeByName(String name){
        return employeeRepository.findAll().stream()
                .filter(employee -> employee.getFullName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public List<Employee> searchEmployeeByFilter(EmployeeFilter filter){
        return employeeRepository.findAll().stream()
                .filter(employee -> employee.getFullName().toLowerCase().contains(filter.getName().toLowerCase()))
                .filter(employee -> employee.getDepartment().toLowerCase().contains(filter.getDepartment().toLowerCase()))
                .toList();
    }

    public Employee addEmployee(Employee employee){
        employeeRepository.save(employee);
        return employee;
    }

    public Employee updateEmployee(Integer id, Employee updateEmployee){
        if(employeeRepository.findEmployeeById(id).isPresent()){
            employeeRepository.updateEmployee(id,updateEmployee);
            return updateEmployee;
        }
        return null;
    }

    public boolean deleteEmployee(Integer id){
        return employeeRepository.deleteEmployee(id);
    }
}
