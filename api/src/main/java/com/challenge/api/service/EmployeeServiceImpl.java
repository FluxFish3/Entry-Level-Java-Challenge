package com.challenge.api.service;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import java.time.Instant;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService {
    List<Employee> employees = new ArrayList<>();

    @Override
    public List<Employee> getAllEmployees() {
        //This deletes employees added from CreateEmployee, but this is just mock data
        employees.clear();

        //Create a few mock Employees and add them to the list.
        EmployeeImpl employee1 = new EmployeeImpl();
        employee1.setUuid(UUID.randomUUID());
        employee1.setFirstName("Michael");
        employee1.setLastName("Galiani");
        employee1.setSalary(80000000);
        employee1.setAge(24);
        employee1.setJobTitle("NFL Player");
        employee1.setEmail("michael.galiani@gmail.com");
        employee1.setContractHireDate(Instant.parse("2026-03-12T19:26:14Z"));
        employees.add(employee1);

        EmployeeImpl employee2 = new EmployeeImpl();
        employee2.setUuid(UUID.randomUUID());
        employee2.setFullName("Eli Manning");
        employee2.setSalary(9000000);
        employee2.setAge(22);
        employee2.setJobTitle("Software Engineer");
        employee2.setEmail("elim@gmail.com");
        employee2.setContractHireDate(Instant.parse("2026-03-13T20:36:16Z"));
        employees.add(employee2);

        EmployeeImpl employee3 = new EmployeeImpl();
        employee3.setUuid(UUID.randomUUID());
        employee3.setFirstName("Tom");
        employee3.setLastName("Brady");
        employee3.setSalary(50000);
        employee3.setAge(60);
        employee3.setJobTitle("Janitor");
        employee3.setEmail("tombrady12@gmail.com");
        employee3.setContractHireDate(Instant.parse("2024-07-04T13:32:11Z"));
        employees.add(employee3);

        return employees;
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        for(int i = 0; i < employees.size(); i++) {
            if(employees.get(i).getUuid().equals(uuid)) {
                return employees.get(i);
            }
        }

        return null; //Employee with given UUID not found.
    }

    @Override
    public Employee createEmployee(Object requestBody) {
        EmployeeImpl example_employee = new EmployeeImpl();
        example_employee.setUuid(UUID.randomUUID());
        example_employee.setFirstName("Person");
        example_employee.setLastName("McPersonface");
        example_employee.setFullName("Person McPersonface");
        example_employee.setSalary(100000);
        example_employee.setAge(35);
        example_employee.setJobTitle("Professor");
        example_employee.setEmail("example_email@gmail.com");
        example_employee.setContractHireDate(Instant.parse("2004-01-12T06:17:03Z"));
       
        employees.add(example_employee); //Add the new Employee to the list of Employees.
        return example_employee;
    }

}