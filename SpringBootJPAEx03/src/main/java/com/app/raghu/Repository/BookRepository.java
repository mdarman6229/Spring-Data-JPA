package com.app.raghu.Repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.raghu.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
	
// SQL: select * from booktab where author like ?

	    // JPQL query uses Entity name "Book"
	    @Query("select b from Book b where b.author=?1")
	    List<Book> getBooksByAuthor(String author);
	    @Query("select b from Book b where b.author like ?1or b.Bookcost>2") 
	   List<Book> getBooksByAuthorCost(String author,Double bookCost);
	
		

		
	       
}
