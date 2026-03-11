package com.example.controller;

import com.example.model.Employee;
import com.example.model.UpdateEmployeeRequest;
import com.example.services.EmployeeServices;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api")
public class RestEmployeeController {

    @Autowired
    private EmployeeServices employeeServices;

    @GetMapping(path = "/employee-list")
    public List<Employee> getAllEmployeeList(){
    return   employeeServices.getAllEmployeeList();
    }

    @GetMapping(path = "/employee-list/{id}")
    public Employee getEmployeeById(@PathVariable(name = "id", required = true) String id){
        return employeeServices.getEmployeeById(id);
    }

    @PostMapping(path = "/save-employee")
    public Employee saveEmployee(@RequestBody Employee newEmployee){
        return employeeServices.saveEmployee(newEmployee);
    }

    @DeleteMapping(path = "/delete-emloyee/{id}")
    public boolean deleteEmployee(@PathVariable(name = "id") String id){
        return employeeServices.deleteEmployee(id);
    }

    @PutMapping(path = "/update-employee/{id}")
    public Employee updateEmployee(@PathVariable(name = "id") String id, @RequestBody UpdateEmployeeRequest request){

        return employeeServices.updateEmployee(id, request);
    }
}
