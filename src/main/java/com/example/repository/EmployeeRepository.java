package com.example.repository;

import com.example.model.Employee;
import com.example.model.UpdateEmployeeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    @Autowired
    private List<Employee> employeeList;

    public List<Employee> getAllEmployeeList(){
        return employeeList;
    }

    public Employee getEmployeeById(String id){
        Employee findEmployee= null;
        for (Employee employee: employeeList){
            if (id.equals(employee.getId())){
                findEmployee = employee;
                break;
            }
        }
        return findEmployee;
    }

    public Employee saveEmployee(Employee newEmployee){
        employeeList.add(newEmployee);
        return newEmployee;
    }

    public boolean deleteEmployee(String id){
        Employee deleteEmployee = null;
        for (Employee employee: employeeList){
            if (id.equals(employee.getId())){
                deleteEmployee = employee;
            }
        }
        if (deleteEmployee == null){
            return false;
        }
        employeeList.remove(deleteEmployee);
        return true;
    }

    public Employee findEmployeById(String id){
        Employee findEmployee= null;
        for (Employee employee:employeeList){
            if (employee.getId().equals(id)){
                findEmployee = employee;
                break;
            }
        }
        return findEmployee;
    }

    public Employee updateEmployee(String id, UpdateEmployeeRequest request){
        Employee findEmployee = findEmployeById(id);
        if (findEmployee!=null){
             deleteEmployee(id);

             Employee updateEmployee = new Employee();
             updateEmployee.setId(id);
             updateEmployee.setFirstName(request.getFirstName());
             updateEmployee.setLastName(request.getLastName());

             employeeList.add(updateEmployee);
             return updateEmployee;
        }
        return null;
    }
}
