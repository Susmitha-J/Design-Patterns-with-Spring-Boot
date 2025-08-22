package com.tech.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tech.service.EmployeeService;
import com.tech.service.EmployeeVisitor;
import com.tech.service.impl.ContractEmployeeServiceImpl;
import com.tech.service.impl.EmployeeIterator;
import com.tech.service.impl.EmployeeVisitorImpl;
import com.tech.service.impl.FullTimeEmployeeServiceImpl;
import com.tech.service.impl.PartTimeEmployeeServiceImpl;

@Controller
public class EmployeeController {
	
		// Instance 1 for Full-time Employee
		FullTimeEmployeeServiceImpl fullTimeEmployee1 = new FullTimeEmployeeServiceImpl(0.25,60000,5000,4000);

		// Instance 2 for Full-time Employee
		FullTimeEmployeeServiceImpl fullTimeEmployee2 = new FullTimeEmployeeServiceImpl(0.22,75000,6000,4500);
		
		// Instance 3 for Full-time Employee
		FullTimeEmployeeServiceImpl fullTimeEmployee3 = new FullTimeEmployeeServiceImpl(0.23,95000,4000,5500);
		
	    // Instance 1 for Part-time Employee
    	PartTimeEmployeeServiceImpl partTimeEmployee1 = new PartTimeEmployeeServiceImpl(25,20,0.15);

    	// Instance 2 for Part-time Employee
    	PartTimeEmployeeServiceImpl partTimeEmployee2 = new PartTimeEmployeeServiceImpl(30,15,0.18);
    	
    	// Instance 3 for Part-time Employee
    	PartTimeEmployeeServiceImpl partTimeEmployee3 = new PartTimeEmployeeServiceImpl(35,10,0.20);
        
        // Instance 1 for Contract Employee
    	ContractEmployeeServiceImpl contractEmployee1 = new ContractEmployeeServiceImpl(240000,36,1);

    	// Instance 2 for Contract Employee
    	ContractEmployeeServiceImpl contractEmployee2 = new ContractEmployeeServiceImpl(180000,24,1);
    	
    	// Instance 3 for Contract Employee
    	ContractEmployeeServiceImpl contractEmployee3 = new ContractEmployeeServiceImpl(250000,48,1);
    	
    	@Autowired
    	private EmployeeIterator empItrObj;
	
	@GetMapping("/")
	public String getAllUser(Model m) {
		return "index";
	}
	
	@GetMapping("/computeFullTimePay")
    public String computeFullTimePay(Model m) {
		
		List<EmployeeService> fullTimeEmployeeList = new ArrayList<>();

		fullTimeEmployeeList.add(fullTimeEmployee1);
		fullTimeEmployeeList.add(fullTimeEmployee2);
		fullTimeEmployeeList.add(fullTimeEmployee3);

        List<Double> res = empItrObj.iterateAndCalculatePay(fullTimeEmployeeList);
        
        System.out.println(res);
        
        m.addAttribute("empsAttr", res);
        m.addAttribute("empTitle", "Full Time");

        return "index";
    }

    @GetMapping("/computePartTimePay")
    public String computePartTimePay(Model m) {
    	
    	List<EmployeeService> partTimeEmployeeList = new ArrayList<>();

    	partTimeEmployeeList.add(partTimeEmployee1);
    	partTimeEmployeeList.add(partTimeEmployee2);
    	partTimeEmployeeList.add(partTimeEmployee3);
        
        List<Double> res = empItrObj.iterateAndCalculatePay(partTimeEmployeeList);
        
        System.out.println(res);
        
        m.addAttribute("empsAttr", res);
        m.addAttribute("empTitle", "Part Time");
        
        return "index";
    }

    @GetMapping("/computeContractPay")
    public String computeContractPay(Model m) {
    	
    	List<EmployeeService> contractEmployeeList = new ArrayList<>();

    	contractEmployeeList.add(contractEmployee1);
    	contractEmployeeList.add(contractEmployee2);
    	contractEmployeeList.add(contractEmployee3);
    	
        List<Double> res = empItrObj.iterateAndCalculatePay(contractEmployeeList);
        
        System.out.println(res);
        
        m.addAttribute("empsAttr", res);
        m.addAttribute("empTitle", "Contract");

        return "index";
    }

    @GetMapping("/calculateAverages")
    public String calculateAverages(Model m) {
    	List<EmployeeService> fullTimeEmployeeList = new ArrayList<>();

    	fullTimeEmployeeList.add(fullTimeEmployee1);
    	fullTimeEmployeeList.add(fullTimeEmployee2);
    	fullTimeEmployeeList.add(fullTimeEmployee3);
    	
    	EmployeeVisitor visitor = new EmployeeVisitorImpl();
    	
		double fullTimeSum = 0, fullTimeEmpAvg = 0;
		
		for(EmployeeService item : fullTimeEmployeeList){
			fullTimeSum = fullTimeSum + item.accept(visitor);
		}
		
		fullTimeEmpAvg = fullTimeSum/fullTimeEmployeeList.size();
		System.out.println(fullTimeEmpAvg);
		
		List<EmployeeService> partTimeEmployeeList = new ArrayList<>();

    	partTimeEmployeeList.add(partTimeEmployee1);
    	partTimeEmployeeList.add(partTimeEmployee2);
    	partTimeEmployeeList.add(partTimeEmployee3);
		
		double partTimeSum = 0, partTimeEmpAvg = 0;
		
		for(EmployeeService item : partTimeEmployeeList){
			partTimeSum = partTimeSum + item.accept(visitor);
		}
		
		partTimeEmpAvg = partTimeSum/partTimeEmployeeList.size();
		System.out.println(partTimeEmpAvg);
		
		List<EmployeeService> contractEmployeeList = new ArrayList<>();

    	contractEmployeeList.add(contractEmployee1);
    	contractEmployeeList.add(contractEmployee2);
    	contractEmployeeList.add(contractEmployee3);
		
		double contractEmpSum = 0, contractEmpAvg = 0;
		
		for(EmployeeService item : contractEmployeeList){
			contractEmpSum = contractEmpSum + item.accept(visitor);
		}
		
		contractEmpAvg = contractEmpSum/contractEmployeeList.size();
		System.out.println(contractEmpAvg);
		
		m.addAttribute("fullTimeAvgAttr", fullTimeEmpAvg);
		m.addAttribute("partTimeAvgAttr", partTimeEmpAvg);
		m.addAttribute("contractAvgAttr", contractEmpAvg);    	
		
		m.addAttribute("empTitle", "Averages");
    	
        return "index";
    }

    @GetMapping("/calculateRanges")
    public String calculateRanges(Model m) {
    	List<EmployeeService> fullTimeEmployeeList = new ArrayList<>();

    	fullTimeEmployeeList.add(fullTimeEmployee1);
    	fullTimeEmployeeList.add(fullTimeEmployee2);
    	fullTimeEmployeeList.add(fullTimeEmployee3);
    	
    	EmployeeVisitor visitor = new EmployeeVisitorImpl();
    	
		double fullTimeMin = 0, fullTimeMax = 0;
		
		ArrayList<Double> fullTimePayOutputs = new ArrayList<Double>();
		
		for(EmployeeService item : fullTimeEmployeeList){
			fullTimePayOutputs.add(item.accept(visitor));
		}
		
		fullTimeMin = Collections.min(fullTimePayOutputs);
		fullTimeMax = Collections.max(fullTimePayOutputs);
		
		List<EmployeeService> partTimeEmployeeList = new ArrayList<>();

    	partTimeEmployeeList.add(partTimeEmployee1);
    	partTimeEmployeeList.add(partTimeEmployee2);
    	partTimeEmployeeList.add(partTimeEmployee3);
		
    	double partTimeMin = 0, partTimeMax = 0;
		
		ArrayList<Double> partTimePayOutputs = new ArrayList<Double>();
		
		for(EmployeeService item : partTimeEmployeeList){
			partTimePayOutputs.add(item.accept(visitor));
		}
		
		partTimeMin = Collections.min(partTimePayOutputs);
		partTimeMax = Collections.max(partTimePayOutputs);
		
		List<EmployeeService> contractEmployeeList = new ArrayList<>();

    	contractEmployeeList.add(contractEmployee1);
    	contractEmployeeList.add(contractEmployee2);
    	contractEmployeeList.add(contractEmployee3);
		
    	double contractMin = 0, contractMax = 0;
		
		ArrayList<Double> contractPayOutputs = new ArrayList<Double>();
		
		for(EmployeeService item : contractEmployeeList){
			contractPayOutputs.add(item.accept(visitor));
		}
		
		contractMin = Collections.min(partTimePayOutputs);
		contractMax = Collections.max(partTimePayOutputs);
		
		m.addAttribute("fullTimeMinAttr", fullTimeMin);
		m.addAttribute("fullTimeMaxAttr", fullTimeMax);
		m.addAttribute("partTimeMinAttr", partTimeMin);
		m.addAttribute("partTimeMaxAttr", partTimeMax);
		m.addAttribute("contractMinAttr", contractMin); 
		m.addAttribute("contractMaxAttr", contractMax);
		
		m.addAttribute("empTitle", "Min & Max Values");
    	
        return "index";
    }

}
