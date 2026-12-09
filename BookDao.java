package com.example.demo.dao;

import com.example.demo.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookDao {
    Book save(Book book);
    List<Book> findAll();
    Optional<Book> findById(Long id);
    Book update(Long id, Book book);
    void deleteById(Long id);
    List<Book> findByAuthor(String author);
    List<Book> findByCategory(String category);
    List<Book> findAvailableBooks();
    Book issueBook(Long id, int quantity);
    Book returnBook(Long id, int quantity);
}
