package com.tech.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tech.service.EmployeeService;
import com.tech.service.EmployeeVisitor;

@Service
public class FullTimeEmployeeServiceImpl implements EmployeeService {
	// Full-time employee class
	    // Implement methods and attributes for full-time employees
		
		private double taxWithholdingRate;
		private double grossIncome;
		private double healthcareDeduction;
		private double deduction401K;
		
		public FullTimeEmployeeServiceImpl() {
			super();
		}
		
		public FullTimeEmployeeServiceImpl(double taxWithholdingRate, double grossIncome, double healthcareDeduction, double deduction401k) {
			super();
			this.taxWithholdingRate = taxWithholdingRate;
			this.grossIncome = grossIncome;
			this.healthcareDeduction = healthcareDeduction;
			this.deduction401K = deduction401k;
		}

		public double getGrossIncome() {
			return grossIncome;
		}

		public void setGrossIncome(double grossIncome) {
			this.grossIncome = grossIncome;
		}

		public double getHealthcareDeduction() {
			return healthcareDeduction;
		}

		public void setHealthcareDeduction(double healthcareDeduction) {
			this.healthcareDeduction = healthcareDeduction;
		}

		public double getDeduction401K() {
			return deduction401K;
		}

		public void setDeduction401K(double deduction401k) {
			deduction401K = deduction401k;
		}

		public double getTaxWithholdingRate() {
			return taxWithholdingRate;
		}

		public void setTaxWithholdingRate(double taxWithholdingRate) {
			this.taxWithholdingRate = taxWithholdingRate;
		}

	    @Override
	    public double computePay() {
	    	double periodPay=0;
	        // Calculation for full-time employee payroll
	        // Apply the provided formula
	    	periodPay = (this.grossIncome - this.healthcareDeduction - this.deduction401K * (1 - this.taxWithholdingRate));
	    	
	        return periodPay;
	    }
	    
	    @Override
		public double accept(EmployeeVisitor visitor) {
			// TODO Auto-generated method stub
			return visitor.visit(this);
		}

		
	}
