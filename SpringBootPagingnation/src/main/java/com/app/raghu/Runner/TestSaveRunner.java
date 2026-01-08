package com.app.raghu.Runner;
import com.app.raghu.Entity.Employee;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.app.raghu.Repository.EmployeeRepository;

@Component
@Order(10)
public class TestSaveRunner implements CommandLineRunner {


	
	@Autowired
	private EmployeeRepository repo;

    

	@Override
	public void run(String... args) throws Exception {
		
		Employee e1 = new Employee(10, "AAC", 10.00, "B.A");
        Employee e2 = new Employee(11, "AAA", 100.00, "Dev");
        Employee e3 = new Employee(12, "AAB", 200.00, "B.A");
        Employee e4 = new Employee(13, "AAC", 300.00, "C.A");
        Employee e5 = new Employee(14, "AAD", 400.00, "MCA");
        Employee e6 = new Employee(15, "AAE", 500.00, "BCA");
        Employee e7 = new Employee(16, "AAF", 600.00, "BTECH");
        Employee e8 = new Employee(17, "AAG", 700.00, "MTECH");

        
        repo.saveAll(Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8));
       
       
		
	}

}
