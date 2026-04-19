package com.ac.book_service.dao;

import java.util.List;

import com.ac.book_service.entity.Book;

public interface BookDao {
	List<Book> getAllBooks();
	List<Book> getBookByAuthorName(String author);
	void save(Book b);
	void update(Book b);
}
