package com.tech.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tech.service.EmployeeService;
import com.tech.service.EmployeeVisitor;

@Service
public class EmployeeVisitorImpl implements EmployeeVisitor {

	@Override
    public double visit(FullTimeEmployeeServiceImpl employee) {
		
        return employee.computePay();
    }
	
	@Override
    public double visit(PartTimeEmployeeServiceImpl employee) {
		
        return employee.computePay();
    }
	
	@Override
    public double visit(ContractEmployeeServiceImpl employee) {
		
        return employee.computePay();
    }
		
}
