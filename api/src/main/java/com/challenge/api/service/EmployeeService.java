package com.challenge.api.service;
import java.util.List;
import java.util.UUID;
import com.challenge.api.model.Employee;

public interface EmployeeService {
   
    public List<Employee> getAllEmployees();

    public Employee getEmployeeByUuid(UUID uuid);

    public Employee createEmployee(Object requestBody);
}