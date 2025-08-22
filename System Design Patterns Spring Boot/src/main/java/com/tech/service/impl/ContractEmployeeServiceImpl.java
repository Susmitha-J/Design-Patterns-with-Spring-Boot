package com.tech.service.impl;

import org.springframework.stereotype.Service;

import com.tech.service.EmployeeService;
import com.tech.service.EmployeeVisitor;

@Service
public class ContractEmployeeServiceImpl implements EmployeeService {
	// Contract employee class
	
	private double contractTotal;
	private int contractPeriod;
	private int payInterval;
	
	public ContractEmployeeServiceImpl(double contractTotal, int contractPeriod, int payInterval) {
		super();
		this.contractTotal = contractTotal;
		this.contractPeriod = contractPeriod;
		this.payInterval = payInterval;
	}

	public ContractEmployeeServiceImpl() {
		super();
	}
	
    // Implement methods and attributes for contract employees
	
	public double getContractTotal() {
		return contractTotal;
	}

	public void setContractTotal(double contractTotal) {
		this.contractTotal = contractTotal;
	}

	public int getContractPeriod() {
		return contractPeriod;
	}

	public void setContractPeriod(int contractPeriod) {
		this.contractPeriod = contractPeriod;
	}

	public int getPayInterval() {
		return payInterval;
	}

	public void setPayInterval(int payInterval) {
		this.payInterval = payInterval;
	}
	
	@Override
	public double accept(EmployeeVisitor visitor) {
		// TODO Auto-generated method stub
		return visitor.visit(this);
	}
    
	@Override
    public double computePay() {
        // Calculation for contract employee payroll
    	double periodPay = 0;
        // Apply the provided formula
    	periodPay = this.contractTotal/(this.contractPeriod/this.payInterval);
        return periodPay;
    }
}
