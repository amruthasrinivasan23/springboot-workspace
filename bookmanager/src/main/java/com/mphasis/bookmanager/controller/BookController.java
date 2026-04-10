package com.mphasis.bookmanager.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.bookmanager.model.Book;
import com.mphasis.bookmanager.service.BookService;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
	@Autowired
	private BookService bookService;
	@GetMapping
public ResponseEntity<List<Book>> getBooks() {
	return ResponseEntity.ok(bookService.getAllBooks());
}
	
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBook(@PathVariable("id") String id){
		return ResponseEntity.ok(bookService.getBook(id));
	}

	@PostMapping
	public ResponseEntity<Book> saveBook(@RequestBody Book book){
		return ResponseEntity.ok(bookService.save(book));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Book> delBook(@PathVariable("id") String id){
		return  ResponseEntity.ok(bookService.delBook(id));
	}
	@GetMapping("/author/{author}")
	public ResponseEntity<List<Book>> getAuthorById(@PathVariable("author") String author){
		return ResponseEntity.ok(bookService.getAuthorById(author));
	}
}
