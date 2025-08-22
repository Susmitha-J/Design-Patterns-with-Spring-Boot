package com.tech.service;

import com.tech.service.impl.ContractEmployeeServiceImpl;
import com.tech.service.impl.FullTimeEmployeeServiceImpl;
import com.tech.service.impl.PartTimeEmployeeServiceImpl;

public interface EmployeeVisitor {
	double visit(FullTimeEmployeeServiceImpl employee);
    double visit(PartTimeEmployeeServiceImpl employee);
    double visit(ContractEmployeeServiceImpl employee);
}
