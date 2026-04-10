package com.mphasis.bookmanager.service;

import java.util.ArrayList;
import java.util.List;

import com.mphasis.bookmanager.model.Book;

public interface BookService {
public List<Book> getAllBooks();
public Book getBook(String id);
public Book save(Book book);
public Book delBook(String id); 
public List<Book> getAuthorById(String author);
}
