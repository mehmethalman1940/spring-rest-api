package com.example.config;

import com.example.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public List<Employee> employeeList(){
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Halman","Mehmet", "1"));
        employeeList.add(new Employee("Ararat","Orhan","2"));
        employeeList.add(new Employee("Halman","Kıymet","3"));
        employeeList.add(new Employee("Akar","Rıdvan","4"));
        employeeList.add(new Employee("Emine","Özdil","5"));

        return employeeList;
    }

}
