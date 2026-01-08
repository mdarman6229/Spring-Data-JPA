package com.app.raghu.runner;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.entity.Product;
import com.app.raghu.repo.ProductRepository;

@Component
public class ProductDataRunner implements CommandLineRunner {
	
	@Autowired
	ProductRepository repo;

	@Override
	public void run(String... args) throws Exception {
		
		
		Product p1=new Product();
		p1.setProbId(101);
		p1.setProdcode("PEN");
		p1.setColors(Arrays.asList("RE","GR","BL"));
		
		
		Set<String> s1=new LinkedHashSet<String>();
		s1.add("MI");
		s1.add("LA");
		s1.add("SF");
		
		p1.setModels(s1);
		
		Map<String, String> m1=new LinkedHashMap<String, String>();
		m1.put("D1", "ABC");
		m1.put("D2", "XYZ");
		
		p1.setDetails(m1);
        
		repo.save(p1);

	}

}
