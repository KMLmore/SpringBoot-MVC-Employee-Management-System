package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Employee;

public interface EmployeeService
{
	public void saveEmployee(Employee emp);
	List<Employee> getEmployees();
	
	void deleteEmployee(int eid);
}
