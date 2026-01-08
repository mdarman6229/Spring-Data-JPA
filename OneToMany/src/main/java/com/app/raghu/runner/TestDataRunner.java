package com.app.raghu.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.entity.Model;
import com.app.raghu.entity.Product;
import com.app.raghu.repo.ModelRepository;
import com.app.raghu.repo.ProductRepository;

@Component
public class TestDataRunner implements CommandLineRunner {
	
	@Autowired
	private ProductRepository prepo;
	
	@Autowired
	private ModelRepository mrepo;
	

	@Override
	public void run(String... args) throws Exception {
		
		Model m1=new Model(1012,"XYZ-A","4GB-128GB-RED");
		Model m2=new Model(1013,"MNO-B","6GB-256GB-GREEN");
		Model m3=new Model(1014,"ABC-C","8GB-64GB-BLUE");
		Model m4=new Model(1011,"BEF-D","16GB-132GB-WHITE");
		
		Product p1=new Product(10,"ABCD-XYZ",Arrays.asList(m1,m2));
		Product p2=new Product(11,"ABCD-MNO",Arrays.asList(m3,m4));
		
	    mrepo.save(m1);
	    mrepo.save(m2);
	    mrepo.save(m3);
	    mrepo.save(m4);
	    
	    prepo.save(p1);
	    prepo.save(p2);
	    System.out.println("****************");
	    prepo.findAll();
	    System.out.println("-------------------");

	}

}
