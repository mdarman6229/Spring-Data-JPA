package com.app.raghu.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.Entity.Student;
import com.app.raghu.repo.StudentRepository;
@Component
public class TestOprRunner implements CommandLineRunner {
	
	@Autowired
	private StudentRepository repo;

	@Override
	public void run(String... args) throws Exception {
		
		System.out.println(repo.getClass());
		Student st=new Student();
		st.setStdId(101);
		st.setStdName("Arman");
		st.setStdFee(20000.00);
		
		repo.save(st); //INSERT OR UPDATE

	}

}
