package com.app.raghu.Runner;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import com.app.rahgu.SpringBootJpaEx03Application;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.Repository.BookRepository;
import com.app.raghu.entity.Book;


@Component
public class TestBookRunner implements CommandLineRunner {

    private final SpringBootJpaEx03Application springBootJpaEx03Application;
    
	@Autowired
	private BookRepository repo;

    TestBookRunner(SpringBootJpaEx03Application springBootJpaEx03Application) {
        this.springBootJpaEx03Application = springBootJpaEx03Application;
    }
	
	@Override
	public void run(String... args) throws Exception {

	    repo.saveAll(Arrays.asList(
	            new Book(101,"java","Arman",1000.0,"Backend"),
	            new Book(102,"python","Murtuja",2000.0,"Backend"),
	            new Book(103,"Mern stack","Farhan",3000.0,"Backend"),
	            new Book(104,"Faiz","Faiz",1000.0,"Backend"),
	            new Book(105,"c++","Arbaaz",3000.0,"Backend")
	    ));
	    
//	    System.out.println("=== Data Saved Successfully ===");
//
//	    List<Book> books = repo.getBooksByAuthor("Arman");
//	    System.out.println("=== Books Found for Author: Arman ===");
//	    books.forEach(System.out::println);
	    
	    repo.getBooksByAuthorCost("Arman", 1000.0).forEach(System.out::println);
	}

}
