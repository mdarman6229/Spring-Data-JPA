package com.app.raghu.Repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.raghu.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
	
//	List<Book> findByAuthor(String author);
//	List<Book> findByAuthorIs(String author);
//	List<Book> findByAuthorEquals(String author);
//	
//	List<Book> findByBookType(String bookType);
	
//	        findBy-->Select+where=!=,><null,not null or not...
//			select * from book where book_cost=?
	
//    List<Book> findByBookCostLessThanEqual(Double bookcost);
//    select * from book where author is null;
//	List<Book> findByAuthorIsNull();
	
//	--------*Operator*---------
////	     Select * from book where author like 'input';
//	      List<Book> findByAuthorLike(String author);
//	      
////	      Select * from book where author like 'input';
//	      List<Book> findByAuthorStartingWith(String input);
//	      
////	      Select * from book where author like 'input';
//	      List<Book> findByAuthorEndingWith(String input);
//	      
////	      Select * from book where author like 'input';
//	      List<Book> findByAuthorContaining(String input);
	
//	      select * from book where author like ? order by bookname desc;
	      List<Book> findByAuthorLikeOrderByBookNameDesc(String expression);

//        -----------And / OR----------------------------
	
//	      select * from book where bookId=? or bookType like=?
//	      List<Book> findByBookIdLessThanEqualorBookTypeLike(Integer id,String input);
	      
//		  SQL:-select * from book where bookcost!= and author not like ?
			
			
//			----------------Single row------------------
	      
//	       Optional<Book> findByBookIdIs(Integer id);
	      
	      
	      List<Book> findByBookIdBetween(Integer id1,Integer id2);

		

		
	       
}
