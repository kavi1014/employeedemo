package com.example.employeedemo.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.employeedemo.model.Employee;

public interface EmployeeRepository extends MongoRepository<Employee, String> {
    
}
