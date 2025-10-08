package com.example.employyers.service;

import com.example.employyers.model.Employee;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;


@Service
public class DepartmentService {

    private final EmployeeService employeeService;

    public DepartmentService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    public Employee getMinSalaryEmployee(int departmentId) {
        return employeeService.getEmployees().values().stream()
                .filter(employee -> employee.getDepartment() == departmentId)
                .min(Comparator.comparingInt(Employee::getSalary))
                .orElseThrow(() -> new NoSuchElementException("Нет сотрудников в отделе " + departmentId));
    }

    public Employee getMaxSalaryEmployee(int departmentId) {
        return employeeService.getEmployees().values().stream()
                .filter(employee -> employee.getDepartment() == departmentId)
                .max(Comparator.comparingInt(Employee::getSalary))
                .orElseThrow(() -> new NoSuchElementException("Нет сотрудников в отделе " + departmentId));
    }

    // все сотрудники группируются по отделам
    public Map<Integer, List<Employee>> groupEmployeesByDepartment() {
        return employeeService.getEmployees().values().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    // сотрудники по конкретному отделу
    public List<Employee> getEmployeesByDepartment(Integer departmentId) {
        if (departmentId == null) {
            throw new IllegalArgumentException("departmentId должен быть задан для поиска по отделу");
        }
        return employeeService.getEmployees().values().stream()
                .filter(employee -> employee.getDepartment() == departmentId)
                .collect(Collectors.toList());
    }

}

