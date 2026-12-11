package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testAddEmployee() {
        Employee employee =
                new Employee(1, "Priya", "IT", 30000);

        when(employeeRepository.save(employee))
                .thenReturn(employee);

        Employee result = employeeService.addEmployee(employee);

        assertEquals("Priya", result.getName());
        verify(employeeRepository).save(employee);
    }

    @Test
    void testGetAllEmployees() {
        when(employeeRepository.findAll())
                .thenReturn(Arrays.asList(
                        new Employee(1, "Priya", "IT", 30000)
                ));

        assertEquals(1, employeeService.getAllEmployees().size());
    }

    @Test
    void testGetEmployeeById() {
        Employee employee =
                new Employee(1, "Priya", "IT", 30000);

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1);

        assertEquals("Priya", result.getName());
    }

    @Test
    void testUpdateEmployee() {
        Employee existing =
                new Employee(1, "Priya", "IT", 30000);

        Employee updated =
                new Employee(1, "Priya", "HR", 35000);

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(employeeRepository.save(existing))
                .thenReturn(existing);

        Employee result =
                employeeService.updateEmployee(1, updated);

        assertEquals("HR", result.getDepartment());
        assertEquals(35000, result.getSalary());

        verify(employeeRepository).save(existing);
    }

    @Test
    void testDeleteEmployee() {
        when(employeeRepository.existsById(1))
                .thenReturn(true);

        boolean result = employeeService.deleteEmployee(1);

        assertTrue(result);
        verify(employeeRepository).deleteById(1);
    }
}
