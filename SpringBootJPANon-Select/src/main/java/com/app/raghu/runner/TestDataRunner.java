package com.app.raghu.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.Repositry.ProductRepositry;
import com.app.raghu.entity.Product;

@Component
public class TestDataRunner implements CommandLineRunner {
	
	@Autowired
	private ProductRepositry repo;

	@Override
	public void run(String... args) throws Exception {
		
//		repo.save(new Product(101,"AA",201.00));
//		
//		System.out.println("___________________");
//		
//		int count=repo.updateNameById("Pen",101);
//		System.out.println(count);
//		
//		int delete=repo.removeById(101);
//		System.out.println(delete);
		
	    Product p1=new Product();
	    p1.setProdName("Mathmatics");
	    p1.setProdCost(200.00);
	    p1=repo.save(p1);
	    
	    System.out.println(p1.getProdId());

	}

}
