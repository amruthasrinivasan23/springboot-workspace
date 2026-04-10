package com.mphasis.bookmanager;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mphasis.bookmanager.dao.BookDAO;
import com.mphasis.bookmanager.model.Book;
import com.mphasis.bookmanager.service.BookService;

@SpringBootApplication
public class BookmanagerApplication {
//	@Autowired
  //  private BookDAO bookDAO;
//	@Autowired
	//private BookService bookService;
	public static void main(String[] args) {
		SpringApplication.run(BookmanagerApplication.class, args);
	}
/*    
@Bean
CommandLineRunner commandLineRunner() {
	return (args)-> {
		//Iterator<Book> books = bookDAO.findAll().iterator();
		//while(books.hasNext()) {
			//Book b = books.next();
			//System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
		
		
		//List<Book> books = bookDAO.findAll();
		//for (Book b : books) {
		//	System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
		//}
		
		
		//Optional<Book>  op = bookDAO.findById("B1");
		//if(op.isPresent()) {
		//	Book b = op.get();
		//	System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
		//}
		
	//	List<Book> books = bookDAO.findByAuthor("Martin Fowler");
	//	for (Book b : books) {
	//	System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
	//		}
		
		
	//	Book b = bookDAO.foo("B1");
	//	System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
		
		List<Book> books = bookService.getAllBooks();
		for (Book b : books) {
			System.out.println(b.getId() + "," + b.getTitle() + "," + b.getAuthor());
		}
		};
	}
	*/
}