package com.app.raghu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class chechObjRunner implements CommandLineRunner {
    
	@Autowired
	private EmailConfig em;
	@Override
	public void run(String... args) throws Exception {
		System.out.println(em);

	}
	

}
