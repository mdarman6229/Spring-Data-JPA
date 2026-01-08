package com.app.raghu;

import com.app.raghu.Entity.Employee;
import com.app.raghu.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
public class TestFechData implements CommandLineRunner {

    @Autowired
    private EmployeeRepository repo;

    @Override
    public void run(String... args) throws Exception {

        Iterable<Employee> list1=repo.findAll(Sort.by("empSal"));
        list1.forEach(System.out::println);

    }
}
