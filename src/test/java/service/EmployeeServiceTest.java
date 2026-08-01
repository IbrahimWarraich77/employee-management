package com.ibrahim.employeemanagement.service;

import com.ibrahim.employeemanagement.dto.EmployeeRequestDTO;
import com.ibrahim.employeemanagement.dto.EmployeeResponseDTO;
import com.ibrahim.employeemanagement.entity.Employee;
import com.ibrahim.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testSaveEmployee() {

        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setName("Ali");
        request.setEmail("ali@gmail.com");
        request.setDepartment("IT");
        request.setSalary(50000);

        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());

        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        EmployeeResponseDTO response = employeeService.saveEmployee(request);

        assertNotNull(response);
        assertEquals("Ali", response.getName());
        assertEquals("ali@gmail.com", response.getEmail());

        verify(employeeRepository, times(1)).save(any(Employee.class));
    }
}