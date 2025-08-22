package com.tech.service;

import org.springframework.stereotype.Service;

public interface EmployeeService {
	
	double taxWithholdingRate=0;
	
	double computePay();
	
	double accept(EmployeeVisitor visitor);
}
