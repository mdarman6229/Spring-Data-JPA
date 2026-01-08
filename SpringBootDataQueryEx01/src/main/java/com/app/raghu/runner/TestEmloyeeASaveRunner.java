package com.app.raghu.runner;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.app.raghu.SpringBootDataQueryEx01Application;
import com.app.raghu.entity.Employee;
import com.app.raghu.repo.EmployeeRepository;

@Component
public class TestEmloyeeASaveRunner implements CommandLineRunner{

    private final SpringBootDataQueryEx01Application springBootDataQueryEx01Application;
	
	@Autowired
	private EmployeeRepository repo;

    TestEmloyeeASaveRunner(SpringBootDataQueryEx01Application springBootDataQueryEx01Application) {
        this.springBootDataQueryEx01Application = springBootDataQueryEx01Application;
    }
	
	@Override
	public void run(String... args) throws Exception {
		
		repo.saveAll(Arrays.asList(
				new Employee(101,"AA",200.0,"Dev"),
				new Employee(102,"BB",400.0,"MI"),
				new Employee(103,"CC",600.0,"AI"),
				new Employee(104,"DD",800.0,"PI")
				)
				);
//		repo.getAllEmpNames().
//		repo.fetchAllEmps().
		repo.fetchIdAndNames().
		stream().map(obj->obj[0]+" : "+obj[1]).
		forEach(System.out::println);
		
//		System.out.println(repo.getEmpNameById(101));
		
		Optional<String> opt=repo.getEmpNameById(101);
		
		if(opt.isPresent()) {
			System.out.println(opt.get());
		}else {
			System.out.println("Data is not found");
		}
		
		Employee e=repo.fetchEmployeeById(1040)
		.orElseThrow(()->new RuntimeException("Not Found"));
		System.out.println(e);
	}

}
