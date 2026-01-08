package com.app.raghu.runner;

import java.sql.Array;
import java.util.Arrays;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.Entity.Product;
import com.app.raghu.Exceptionn.ProductNotFoundException;
import com.app.raghu.SpringBootJpa02Application;
import com.app.raghu.repo.ProductRepository;

@Component
public class TestOperationRunner implements CommandLineRunner {

    private final SpringBootJpa02Application springBootJpa02Application;
	@Autowired
	private ProductRepository repo;

    TestOperationRunner(SpringBootJpa02Application springBootJpa02Application) {
        this.springBootJpa02Application = springBootJpa02Application;
    }

	@Override
	public void run(String... args) throws Exception {
		
		System.out.println(repo.getClass().getName());
		Product p1=new Product(101,"Raghu1",2000.00);
		Product p2=new Product(102,"Raghu2",2000.00);
		Product p3=new Product(103,"Raghu3",2000.00);
//		repo.save(p1);
//		repo.save(p2);
//		repo.save(p3);
		
	  
		
		repo.saveAll(Arrays.asList(p1,p2,p3));
		
		Iterable<Product> data=repo.findAll();
		
		for(Product p: data) {
			System.out.println(p);
		}
		
		System.out.println("---------------");
		// JDK 1.8Default Method+Lambda Expression
		
		data.forEach(ob->System.out.println(ob));
		
		System.out.println("***************");
//		Default Method+Method References
		data.forEach(System.out::println);
		
		System.out.println(repo.existsById(101));
		System.out.println(repo.existsById(110));
		System.out.println(repo.count());
		
//		fetch one row based on id
		Optional<Product> otp=repo.findById(101);
		if(otp.isPresent()) {
			Product p=otp.get();
			System.out.println(p);
		}else {
			System.out.println("Data is not found");
		}
		
		Product p=repo.findById(101).orElseThrow(()->new ProductNotFoundException("Not exists"));
		System.out.println(p);
		
		Iterable<Product> list=repo.findAllById(Arrays.asList(101,102,107,110,111));
		list.forEach(System.out::println);
		
//		repo.deleteById(102);
//		repo.deleteById(110);
		
		repo.delete(repo.findById(103).orElseThrow(()->new ProductNotFoundException(String.format("%s not having %d", 
				Product.class.getName(),103))));
		repo.deleteAllById(Arrays.asList(101,102,103));
		repo.deleteAll();

	}

}
