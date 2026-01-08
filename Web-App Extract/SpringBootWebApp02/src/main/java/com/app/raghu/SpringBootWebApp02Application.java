package com.app.raghu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.app.raghu.controller.EmployeeController;

@SpringBootApplication
public class SpringBootWebApp02Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext obj = SpringApplication.run(SpringBootWebApp02Application.class, args);

		EmployeeController con = obj.getBean(EmployeeController.class);
		System.out.println(con);

	}

}
