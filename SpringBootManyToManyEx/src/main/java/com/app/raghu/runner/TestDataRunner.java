package com.app.raghu.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.entity.Course;
import com.app.raghu.entity.Student;
import com.app.raghu.repo.CourseRepository;
import com.app.raghu.repo.StudentREpository;

@Component
public class TestDataRunner implements CommandLineRunner {
	
	@Autowired
	private CourseRepository crepo;
	
	@Autowired
	private StudentREpository srepo;

	@Override
	public void run(String... args) throws Exception {
		
		Course c1=new Course(50,"SpringBoot",5000.0);
		Course c2=new Course(51,"SpringMVC",500.0);
		
		crepo.save(c1);
		crepo.save(c2);
		
		Student s1=new Student(10,"Aman","aman90@gmail.com",Arrays.asList(c1,c2));
		Student s2=new Student(11,"Ajay","ajay@gmail.com",Arrays.asList(c1,c2));
		
		srepo.save(s1);
		srepo.save(s2);

	}

}
