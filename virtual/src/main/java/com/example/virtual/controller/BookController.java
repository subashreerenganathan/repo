package com.example.virtual.controller;

import com.example.virtual.model.Book;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.virtual.repository.BookRepository;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:3000") 
@RestController
@RequestMapping("/book")
public class BookController {
	
	private final BookRepository repo;
	
	public BookController(BookRepository repo) {
		this.repo=repo;
	}
	@GetMapping("/all")
	public List<Book> getAllBook(){
		return repo.findAll();
	}
}