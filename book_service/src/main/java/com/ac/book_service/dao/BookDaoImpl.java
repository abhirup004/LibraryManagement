package com.ac.book_service.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ac.book_service.entity.Book;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class BookDaoImpl implements BookDao {
	
	private EntityManager entityManager;
	public BookDaoImpl(EntityManager entityManager) {
		this.entityManager=entityManager;
	}
	@Override
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		TypedQuery<Book> theQuery=entityManager.createQuery("From Book",Book.class);
		return theQuery.getResultList();
	}

	@Override
	public List<Book> getBookByAuthorName(String author) {
		// TODO Auto-generated method stub
		TypedQuery<Book> theQuery = entityManager.createQuery("FROM Book WHERE author = :author", Book.class);
		theQuery.setParameter("author", author);
		return theQuery.getResultList();
	}

	@Override
	@Transactional
	public void save(Book book) {
		// TODO Auto-generated method stub
		entityManager.persist(book);
	}

	@Override
	@Transactional
	public void update(Book book) {
		// TODO Auto-generated method stub
		entityManager.merge(book);
	}

}
