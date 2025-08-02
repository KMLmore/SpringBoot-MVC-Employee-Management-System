package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.app.conctants.credentials;
import com.cjc.app.model.Employee;
import com.cjc.app.service.EmployeeService;

@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService employeeservice;

	@RequestMapping(value = "/")
	public String handleLandingRequest() {
		return "index";
	}

	@RequestMapping(value = "/reg")
	public String handleLandingRegRequest() {
		return "register";
	}

	@RequestMapping(value = "/register")
	public String handleRegisterRequest(@ModelAttribute Employee emp) {
		employeeservice.saveEmployee(emp);
		return "index";
	}
	
	@RequestMapping(value = "/log")
	public String handleLogRequest() {
		return "login";
	}
	
	@RequestMapping(value = "/login")
	public String handleLoginRequest(@RequestParam String username,@RequestParam String password,Model model) 
	{
		System.out.println("username: "+username);
		System.out.println("password: "+password);

		
		if(username.equalsIgnoreCase(credentials.USERNAME) && password.equals(credentials.PASSWORD)) 
		{
			List<Employee> list = employeeservice.getEmployees();
			model.addAttribute("data", list);
			return "sucess";	
		}
		return "index";
	}
	
	@RequestMapping(value="/delete")
	public String handleDeleteRequest(@RequestParam int eid, ModelMap modelmap)
	{	
		System.out.println(eid);
		employeeservice.deleteEmployee(eid);
		
		List <Employee> list= employeeservice.getEmployees();
		modelmap.addAttribute("data",list);
		return "success";
	}
	
	

}
