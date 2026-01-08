package com.app.raghu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.app.raghu.entity.Employee;

@Controller
public class EmployeeController {
	
//	1.To display HTML form inside
//	Path show,HTTP method:Get
	
	@GetMapping("/show")
	public String showForm() {
		return "EmpRegister";
	}
	
//	2.Read the data from HTML form
//	Path : register HTTP method POST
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
