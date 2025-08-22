package com.tech.service.impl;

import org.springframework.stereotype.Service;

import com.tech.service.EmployeeService;
import com.tech.service.EmployeeVisitor;

@Service
public class PartTimeEmployeeServiceImpl implements EmployeeService{
	// Part-time employee class
    // Implement methods and attributes for part-time employees
	private double hourlyRate;
	private double hoursWorked;
	private double taxWithholdingRate;
	
	public PartTimeEmployeeServiceImpl() {
		super();
	}
	
	public PartTimeEmployeeServiceImpl(double hourlyRate, double hoursWorked, double taxWithholdingRate) {
		super();
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
		this.taxWithholdingRate = taxWithholdingRate;
	}
	
	public double getHourlyRate() {
		return hourlyRate;
	}

	public void setHourlyRate(double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}

	public double getHoursWorked() {
		return hoursWorked;
	}

	public void setHoursWorked(double hoursWorked) {
		this.hoursWorked = hoursWorked;
	}

	public double getTaxWithholdingRate() {
		return taxWithholdingRate;
	}

	public void setTaxWithholdingRate(double taxWithholdingRate) {
		this.taxWithholdingRate = taxWithholdingRate;
	}

	@Override
	public double accept(EmployeeVisitor visitor) {
		// TODO Auto-generated method stub
		return visitor.visit(this);
	}
	
	@Override
    public double computePay() {
        // Calculation for part-time employee payroll
    	double periodPay = 0;
        // Apply the provided formula
    	periodPay = this.hourlyRate * this.hoursWorked * (1 - this.taxWithholdingRate);
        return periodPay;
 }
}
