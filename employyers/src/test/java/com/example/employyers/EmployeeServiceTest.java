package com.example.employyers;

import com.example.employyers.exceptions.InvalidInputException;
import com.example.employyers.model.Employee;
import com.example.employyers.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void addEmployee_employeeExists_returnsFalse() {
        boolean added = employeeService.addEmployee("Александр", "Костылев", 1, 5000);
        assertFalse(added);
    }

    @Test
    void removeEmployee_existingEmployee_success() {
        boolean removed = employeeService.removeEmployee("Александр", "Костылев");
        assertTrue(removed);
        assertEquals(9, employeeService.getEmployees().size());
    }

    @Test
    void removeEmployee_nonExisting_returnsFalse() {
        employeeService.removeEmployee("Иван", "Иванов");
        boolean removed = employeeService.removeEmployee("Иван", "Иванов");
        assertFalse(removed);
    }


    @Test
    void findEmployee_existing_returnsEmployee() {
        Employee emp = employeeService.findEmployee("Александр", "Костылев");
        assertNotNull(emp);
        assertEquals("Александр", emp.getFirstName());
    }

    @Test
    void findEmployee_nonExisting_returnsNull() {
        Employee emp = employeeService.findEmployee("Иван", "Иванов");
        assertNull(emp);
    }

    @Test
    void addEmployee_afterRemove_success() {
        employeeService.removeEmployee("Александр", "Костылев");
        boolean added = employeeService.addEmployee("Иван", "Иванов", 1, 50000);
        assertTrue(added);
        assertEquals(10, employeeService.getEmployees().size());
    }
}
