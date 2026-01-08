package com.app.raghu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.app.raghu.bean.Employee;

@Controller
public class EmployeeControoler {
	
//	1. To Display HTML Form inside the Browser
//	PATH: show,HTTP method :GET
	
	@GetMapping("/show")
	public String showForm() {
		return "EmpRegister";
	}
	
	
//	2. To Read Data from HTML Form (MethodAttribute)
//	PATH: Register, HTTP method : POST
	
	@PostMapping("/register")
	public String readData(
			@ModelAttribute Employee employee,
			Model model
			) {
		System.out.println(employee);
		model.addAttribute("obj",employee);
		return "EmpData";
	}
	
	

}
