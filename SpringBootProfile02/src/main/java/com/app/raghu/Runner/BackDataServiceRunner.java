package com.app.raghu.Runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("prod")
//@Profile({"prod","prodsup","uat"})
@Component
public class BackDataServiceRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Back Data Service Runner");

	}

}
