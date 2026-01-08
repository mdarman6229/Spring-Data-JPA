package com.app.raghu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestDataRunner implements CommandLineRunner {
    
	
	@Override
	public void run(String... args) throws Exception {
		
		process p1=new process();
		p1.setCode("AA");
		p1.setPort(55);
		
		
		process p2=new process();
		p2.setCode("AA");
		p2.setPort(55);
		System.out.println(p1.equals(p2));

	}

}
