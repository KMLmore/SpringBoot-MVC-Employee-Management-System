package com.cjc.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Employee;
import com.cjc.app.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public void saveEmployee(Employee emp) 
	{	
		employeeRepository.save(emp);
	}

	@Override
	public List<Employee> getEmployees() 
	{
		List<Employee> list = employeeRepository.findAll();
		return list;
	}

	@Override
	public void deleteEmployee(int eid) {
		// TODO Auto-generated method stub
		
	}


}
