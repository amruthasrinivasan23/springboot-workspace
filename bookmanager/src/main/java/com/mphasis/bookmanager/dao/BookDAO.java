package com.mphasis.bookmanager.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mphasis.bookmanager.model.Book;

@Repository
public interface BookDAO extends CrudRepository<Book, String> {
public List<Book> findAll();
	//public List<Book> findById();

	public List<Book> findByAuthor(String author);
	
	@Query("select b from Book b where b.id=?1")
	public Book foo(String id);
	
}
