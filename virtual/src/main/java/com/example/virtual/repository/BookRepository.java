package com.example.virtual.repository;

import com.example.virtual.model.Book;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    //List<Book> findByTitleContaining(String keyword);
}
