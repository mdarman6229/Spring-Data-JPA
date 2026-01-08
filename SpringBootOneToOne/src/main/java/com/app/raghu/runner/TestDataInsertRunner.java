package com.app.raghu.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.entity.Role;
import com.app.raghu.entity.User;
import com.app.raghu.repo.RoleRepository;
import com.app.raghu.repo.UserRepository;

@Component
public class TestDataInsertRunner implements CommandLineRunner {
	
	
	  @Autowired
	    private UserRepository urepo;

	    @Autowired
	    private RoleRepository rrepo;

	    @Override
	    public void run(String... args) throws Exception {

	        Role r1 = new Role(10, "Admin");
	        Role r2 = new Role(11, "Guest");

	        
	        rrepo.save(r1);
	        rrepo.save(r2);

	        
	        User u1 = new User(503, "Sayed", r1);
	        User u2 = new User(504, "Sam", r2);

	        
	        urepo.save(u1);
	        urepo.save(u2);

	       
	    }
	
	}


