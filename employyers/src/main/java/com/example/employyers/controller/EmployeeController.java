package com.example.employyers.controller;

import com.example.employyers.model.Employee;
import com.example.employyers.service.EmployeeService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.employyers.exceptions.EmployeeException.EmployeeNotFoundException;
import com.example.employyers.exceptions.EmployeeException.EmployeeStorageIsFullException;
import com.example.employyers.exceptions.EmployeeException.EmployeeAlreadyAddedException;

import java.util.Map;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public Map<String, Employee> getAllEmployees() {
        return employeeService.getEmployees();
    }

    @GetMapping("/add")
    public Employee addEmployee(@RequestParam String firstName, @RequestParam String lastName,
                                @RequestParam int department, @RequestParam int salary) {
        String fullName = firstName + " " + lastName;

        if (employeeService.findEmployee(firstName, lastName) != null) {
            throw new EmployeeAlreadyAddedException("Сотрудник уже существует: " + fullName);
        }

        boolean added = employeeService.addEmployee(firstName, lastName, department, salary);
        if (!added) {
            throw new EmployeeStorageIsFullException("Максимальное количество сотрудников достигнуто");
        }

        return employeeService.findEmployee(firstName, lastName);
    }

    @GetMapping("/remove")
    public Employee removeEmployee(@RequestParam String firstName, @RequestParam String lastName) {
        Employee employee = employeeService.findEmployee(firstName, lastName);
        if (employee == null) {
            throw new EmployeeNotFoundException("Сотрудник не найден: " + firstName + " " + lastName);
        }

        boolean removed = employeeService.removeEmployee(firstName, lastName);
        if (!removed) {
            throw new EmployeeNotFoundException("Сотрудник не найден для удаления: " + firstName + " " + lastName);
        }

        return employee;
    }

    @GetMapping("/find")
    public Employee findEmployee(@RequestParam String firstName, @RequestParam String lastName) {
        Employee employee = employeeService.findEmployee(firstName, lastName);
        if (employee == null) {
            throw new EmployeeNotFoundException("Сотрудник не найден: " + firstName + " " + lastName);
        }

        return employee;
    }
}
