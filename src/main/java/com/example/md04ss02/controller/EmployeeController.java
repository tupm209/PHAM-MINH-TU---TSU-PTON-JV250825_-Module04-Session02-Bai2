package com.example.md04ss02.controller;

import com.example.md04ss02.model.dto.EmployeeFilter;
import com.example.md04ss02.model.entity.Employee;
import com.example.md04ss02.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<Employee>> allEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Employee>> findEmployeeById(@PathVariable Integer id){
        Optional<Employee> employee = employeeService.findEmployeeById(id);
        if(employee.isPresent()){
            return ResponseEntity.ok(employee);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> findEmployeeByName(@RequestParam String name){
        List<Employee> foundEmployees = employeeService.searchEmployeeByName(name);
        if(foundEmployees.isEmpty()){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(foundEmployees);
        }
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Employee>> findEmployeeByFilter(@ModelAttribute EmployeeFilter employeeFilter){
        List<Employee> foundEmployeesByFilter = employeeService.searchEmployeeByFilter(employeeFilter);
        if(foundEmployeesByFilter.isEmpty()){
            return ResponseEntity.notFound().build();
        }else{
            return ResponseEntity.ok(foundEmployeesByFilter);
        }
    }

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee){
        Employee createdEmployee = employeeService.addEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id, @RequestBody Employee employee){
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        if(updatedEmployee != null){
            return ResponseEntity.ok(updatedEmployee);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
        if(employeeService.deleteEmployee(id)){
            return ResponseEntity.ok("Xóa thành công nhân viên có ID: " + id);
        }else{
            return ResponseEntity.notFound().build();
        }
    }
}
