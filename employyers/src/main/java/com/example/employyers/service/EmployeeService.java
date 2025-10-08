package com.example.employyers.service;

import com.example.employyers.model.Employee;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class EmployeeService {

    private static final int MAX_EMPLOYEES = 10;
    private static final Map<String, Employee> employees = new HashMap<>();

    public EmployeeService() {
        employees.put("Алексадр Костылев", new Employee("Алексадр Костылев", 1, 5000));
        employees.put("Евгений Aunkere", new Employee("Евгений Aunkere", 2, 600000));
        employees.put("Ростик uglyfacekid", new Employee("Ростик uglyfacekid", 3, 550000));
        employees.put("Кирилл helin139", new Employee("Кирилл helin139", 1, 700000));
        employees.put("Влад lattyk", new Employee("Влад lattyk", 4, 450000));
        employees.put("Даня em0k1d", new Employee("Даня em0k1d", 5, 300000));
        employees.put("Дмитрий sh1ro", new Employee("Дмитрий sh1ro", 2, 980000));
        employees.put("Даня donk", new Employee("Даня donk", 3, 999000));
        employees.put("Илья m0nesy", new Employee("Илья m0nesy", 4, 4000000));
        employees.put("Денис deko Жуков", new Employee("Денис deko Жуков", 1, 10000000));
    }

    public Map<String, Employee> getEmployees() {
        return employees;
    }

    public int getMaxEmployees() {
        return MAX_EMPLOYEES;
    }

    public Employee findEmployee(String firstName, String lastName) {
        String fullName = firstName + " " + lastName;
        return employees.get(fullName);
    }

    public boolean removeEmployee(String firstName, String lastName) {
        String fullName = firstName + " " + lastName;
        if (employees.containsKey(fullName)) {
            employees.remove(fullName);
            return true;
        }
        return false;
    }

    public boolean addEmployee(String firstName, String lastName, int department, int salary) {
        if (employees.size() >= MAX_EMPLOYEES) return false;
        String fullName = firstName + " " + lastName;
        if (employees.containsKey(fullName)) return false;
        employees.put(fullName, new Employee(fullName, department, salary));
        return true;


    }
}
