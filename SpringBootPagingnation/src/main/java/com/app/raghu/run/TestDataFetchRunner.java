package com.app.raghu.run;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Component;

import com.app.raghu.Entity.Employee;
import com.app.raghu.Repository.EmployeeRepository;

@Component
@Order(20)
public class TestDataFetchRunner implements CommandLineRunner {
	
	@Autowired
	private EmployeeRepository repo;

	@Override
	public void run(String... args) throws Exception {
//		Iterable<Employee> list=repo.findAll();
//		list.forEach(System.out::println);
		
//		Case-1 --1 column --ASC order---
//		Iterable<Employee> list2=repo.findAll(Sort.by("empSal"));
//	    list2.forEach(System.out::println);
//		Iterable<Employee> list2=repo.findAll(Sort.by(Direction.ASC,"empSal"));
//		list2.forEach(System.out::println);
		
//		Case-1 --1 column --DESC order---
		
//		Iterable<Employee> list3=repo.findAll(Sort.by(Direction.)));
//		list3.forEach(System.out::println);
		
//		1.Select * from employee order by empSal asc;
		
//		repo.findAll(Sort.by("empSal"))
//		.forEach(System.out::println);
		
//		2.select * from employee order by empSa; desc;
		
		repo.findAll(Sort.by(Direction.DESC,"empSal"))
		.forEach(System.out::println);
		
		
		
		
		
		
		

	}

}
