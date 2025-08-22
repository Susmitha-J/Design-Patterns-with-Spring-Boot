package com.tech.service.impl;

import org.springframework.stereotype.Service;

import com.tech.service.EmployeeService;

@Service
public class EmployeeExpert {
	private EmployeeService empServiceObj;
	// Expert class to calculate payroll
    public double calculateEmployeePay(EmployeeService employee) {
        return employee.computePay();
    }
}
