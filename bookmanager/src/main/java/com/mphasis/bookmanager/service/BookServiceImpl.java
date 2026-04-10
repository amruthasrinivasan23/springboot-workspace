package com.mphasis.bookmanager.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mphasis.bookmanager.dao.BookDAO;
import com.mphasis.bookmanager.model.Book;
@Service
public class BookServiceImpl implements BookService {
	@Autowired
	private BookDAO bookDAO;
@Override
public List<Book> getAllBooks() {
return bookDAO.findAll();
}
@Override
public Book getBook(String id) {
	return bookDAO.findById(id).get();
}
@Override
public Book save(Book book) {
	return bookDAO.save(book);
}

@Override
   public Book delBook(String id) {
       Book b = getBook(id);
       if (b != null) {
           bookDAO.deleteById(id);
       }
       return b;
   }

@Override
    public List<Book> getAuthorById(String author) {
        return bookDAO.findByAuthor(author);
    }

}
