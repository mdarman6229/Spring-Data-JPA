package com.app.raghu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.raghu.entity.Address;
import com.app.raghu.entity.Employee;

@RestController
@RequestMapping("/employee")
public class EmployeeRestController {
	@GetMapping("/find")
	public ResponseEntity<Employee> getOneEmployee(){
		
		Employee emp=new Employee(101,"Md Arman",20000.0,
				new Address("Noida-16","16-A"),
				List.of("M1","M2"),
				Map.of("A",100,"b",200)
				);
		
		return new ResponseEntity<>(emp,HttpStatus.OK);
	}
	
	@PostMapping("/create")
	public ResponseEntity<String> createEmployee(
			@RequestBody Employee employee
			)
	
	{   
		String s=employee.toString();
	    ResponseEntity<String> response=new ResponseEntity<>(s,HttpStatus.OK);
		return response;
	}

}
