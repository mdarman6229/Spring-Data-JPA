package com.app.raghu.Runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
@Component
//@Profile("Default")
@Profile({"qa","default","uat"})
public class DbUserSetUpRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("BdUserRunner Service data");

	}

}
