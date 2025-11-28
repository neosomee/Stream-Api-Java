package com.example.employyers;

import com.example.employyers.model.Employee;
import com.example.employyers.service.DepartmentService;
import com.example.employyers.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private DepartmentService departmentService;

    @Test
    public void getMinSalaryEmployeeDeparment1ReturnMinSalary() {
        when(employeeService.getEmployees()).thenReturn(Map.of(
                "Александр Костылев", new Employee("Александр", "Костылев", 1, 5000),
                "Кирилл helin139", new Employee("Кирилл", "helin139", 1, 700000),
                "Денис Жуков", new Employee("Денис", "Жуков", 1, 1000000)
        ));

        Employee emp = departmentService.getMinSalaryEmployee(1);

        assertNotNull(emp);
        assertEquals("Александр", emp.getFirstName());
        assertEquals(5000, emp.getSalary());
    }

    @Test
    public void getMaxSalaryEmployeeDeparment1ReturnMaxSalary() {
        when(employeeService.getEmployees()).thenReturn(Map.of(
                "Александр Костылев", new Employee("Александр", "Костылев", 1, 5000),
                "Кирилл helin139", new Employee("Кирилл", "helin139", 1, 700000),
                "Денис Жуков", new Employee("Денис", "Жуков", 1, 1000000)
        ));

        Employee emp = departmentService.getMaxSalaryEmployee(1);
        assertNotNull(emp);
        assertEquals("Денис", emp.getFirstName());
        assertEquals(1000000, emp.getSalary());
    }

    @Test
    void getEmployeesByDepartment_null_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> departmentService.getEmployeesByDepartment(null));
    }

}
