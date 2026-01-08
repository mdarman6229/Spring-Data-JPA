package com.app.raghu.Runner;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Component;

import com.app.raghu.Entity.Student;
import com.app.raghu.Repository.StudentRepository;

@Component
public class StudentTestRunner implements CommandLineRunner {
    
	@Autowired
	private StudentRepository repo;
	
	@Override
	public void run(String... args) throws Exception {
		
		Student s1=new Student();
		s1.setStdName("Sam");
		s1.setStdFee(400.0);
		s1.setStdDoj(new Date());
		repo.save(s1);
		
		List<Student> list=repo.findAll();
		System.out.println(list.getClass().getName());
		list.forEach(System.out::println);
		
		Student sob=new Student();
		sob.setStdName("Ajay");
		sob.setStdFee(900.0);
		Example<Student> prob=Example.of(sob);
		repo.findAll(prob).forEach(System.out::println);

	}

}
