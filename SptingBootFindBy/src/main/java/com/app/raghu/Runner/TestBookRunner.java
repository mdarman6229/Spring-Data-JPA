package com.app.raghu.Runner;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.app.raghu.Repository.BookRepository;
import com.app.raghu.entity.Book;




@Component
public class TestBookRunner implements CommandLineRunner {
    
	@Autowired
	private BookRepository repo;
	
	@Override
	public void run(String... args) throws Exception {
		
//		Book b=new Book(101, "Java","Arman",450.0, "kmfn");
//		
//		List<Book> bookList=Arrays.asList(b,new Book(101, "Java","Arman",450.0, "kmfn"));
		
		repo.saveAll(Arrays.asList(
				new Book(101,"java","Arman",1000.0,"Backend"),
				new Book(102,"python","Murtuja",2000.0,"Backend"),
				new Book(103,"Mern stack","Frahan",3000.0,"Backend"),
				new Book(104,"Faiz","Faiz",1000.0,"Backend"),
				new Book(105,"c++","Arbaaz",3000.0,"Backend")
				)
				);
		
//		repo.findByAuthor("Ashok").
//		repo.findByAuthorIs("Raghu").
		
//		repo.findByBookType("backend").
//		forEach(System.out::println);
		
//	repo.findByBookCostLessThanEqual(15000.0).
//		repo.findByAuthorIsNull("Arbaaz").
//		repo.findByAuthorLike("%A").
//		repo.findByAuthorLike("%S").
//		repo.findByAuthorLike("Z%").
//		repo.findByAuthorLike("---").
//		repo.findByAuthorStartingWith("A").
//		repo.findByAuthorEndingWith("n").
//		repo.findByAuthorContaining("R").
		
//		repo.findByBookIdLessThanEqualorBookTypeLike(101, "Front%").
		
//        Optional<Book> opt=repo.findByBookIdIs(1010);
//        if(opt.isPresent()) {
//        	System.out.println(opt.get());
//        }else {
//        	System.out.println("No Data found");
//        }
		
//		repo.findByAuthorLikeOrderByBookNameDesc("A%").
//	    forEach(System.out::println);
		
		repo.findByBookIdBetween(101, 104).
		forEach(System.out::println);
		
		

		
	}

}
