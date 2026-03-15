package com.challenge.api.service;

import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    public List<Employee> getAllEmployees();

    public Employee getEmployeeByUuid(UUID uuid);

    public Employee createEmployee(Object requestBody);
}
