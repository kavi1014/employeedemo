package com.example.employeedemo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeedemo.model.Employee;
import com.example.employeedemo.repositories.EmployeeRepository;

@Service
public class EmployeeService {
    
    @Autowired  
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllemployeesdata() {
        return employeeRepository.findAll();
    }


    public Employee getEmployeeById(String id) {
        return employeeRepository.findById(id).orElse(null);
    }


}
