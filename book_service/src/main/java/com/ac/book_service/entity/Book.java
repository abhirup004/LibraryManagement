package com.ac.book_service.entity;

import org.springframework.stereotype.Repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="book")
public class Book {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Integer id;
	@Column(name="bname")
	private String bname;
	@Column(name="author")
	private String author;
	@Column(name="volume")
	private Integer volume;
	@Column(name="ratings")
	private double ratings;
	@Override
	public String toString() {
		return "Book [id=" + id + ", bname=" + bname + ", author=" + author + ", volume=" + volume + ", ratings="
				+ ratings + "]";
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public Integer getVolume() {
		return volume;
	}
	public void setVolume(Integer volume) {
		this.volume = volume;
	}
	public double getRatings() {
		return ratings;
	}
	public void setRatings(double ratings) {
		this.ratings = ratings;
	}
	public Book() {
		// TODO Auto-generated constructor stub
	}
	public Book(Integer id, String bname, String author, Integer volume, double ratings) {
		this.id = id;
		this.bname = bname;
		this.author = author;
		this.volume = volume;
		this.ratings = ratings;
	}
}