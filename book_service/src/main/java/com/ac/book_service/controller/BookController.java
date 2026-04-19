package com.ac.book_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ac.book_service.dao.BookDao;
import com.ac.book_service.entity.Book;
@RestController
@RequestMapping("/api/books")
public class BookController {

	private BookDao bookDao;
	BookController(BookDao bookDao){
		this.bookDao=bookDao;
	}
	@GetMapping
	private List<Book> getAllBooks() {
		return bookDao.getAllBooks();
	}
	@PostMapping("/add")
	private void addBook(@RequestBody Book b) {
		bookDao.save(b);
	}
	@GetMapping("/author/{author}")
	private List<Book> getBookByAuthor(@PathVariable String author){
		return bookDao.getBookByAuthorName(author);
	}
}
