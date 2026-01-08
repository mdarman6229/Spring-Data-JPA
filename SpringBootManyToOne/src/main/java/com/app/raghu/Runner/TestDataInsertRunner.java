package com.app.raghu.Runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.Repository.DepartmentRepositry;
import com.app.raghu.Repository.EmployeeRepository;
import com.app.raghu.entity.Department;
import com.app.raghu.entity.Employee;

@Component
public class TestDataInsertRunner implements CommandLineRunner {
    
	@Autowired
	private EmployeeRepository erepo;
	
	@Autowired
	private DepartmentRepositry drepo;
	
	@Override
	public void run(String... args) throws Exception {
		
		Department d1=new Department(1054,"Dev","Ajay");
		Department d2=new Department(1055,"QA","SAM");
		Department d3=new Department(1056,"BA","SAYED");
		drepo.save(d1);
		drepo.save(d2);
		drepo.save(d3);
		
		Employee e1=new Employee(10,"SAM",500.0,d1);
		Employee e2=new Employee(11,"RAM",900.0,d1);
		Employee e3=new Employee(12,"SAYED",800.0,d1);
		Employee e4=new Employee(13,"SAYED",900.0,null);
		
		erepo.save(e1);
		erepo.save(e2);
		erepo.save(e3);
		erepo.save(e4);
		
		List<Object[]> list=erepo.getEnameDeptNames();
		for(Object[] ob:list) {
			System.out.println(ob[0]+"---is Working----"+ob[1]);
		}
		
		List<Object[]> list1=erepo.getAllDeptsAndEnamesIfExist();
		for(Object[] ob1:list1) {
			System.out.println(ob1[0]+"---is Working----"+ob1[1]);
		}
		
		List<Object[]> list3=erepo.getAllEnameAndDeptsIfExist();
		for(Object[] ob2:list3) {
			System.out.println(ob2[0]+"---is Working----"+ob2[1]);
		}
		
		

	}

}
