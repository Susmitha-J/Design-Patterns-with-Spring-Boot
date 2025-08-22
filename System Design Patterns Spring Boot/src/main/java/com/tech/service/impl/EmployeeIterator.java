package com.tech.service.impl;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tech.service.EmployeeService;

@Service
public class EmployeeIterator {
	// Iterator class to iterate through the collection of employees
	   
	    public EmployeeIterator(List<EmployeeService> employees) {
	        
	    }

	    public List<Double> iterateAndCalculatePay(List<EmployeeService> employees) {
	    	
	        EmployeeExpert expert = new EmployeeExpert();
	        
	        List<Double> employeesOutputs = new ArrayList<>();
	        
	        for (EmployeeService employee : employees) {
	            double pay = expert.calculateEmployeePay(employee);
	            // Do something with the calculated pay, such as storing it or displaying it
	            System.out.println("Employee payroll: " + pay);
	            employeesOutputs.add(pay);
	        }
	        
	        return employeesOutputs;
	    }
}
