package com.example.demo.service;

import com.example.demo.dao.BookDao;
import com.example.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookDao bookDao;

    public BookServiceImpl(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @Override
    public Book addBook(Book book) {
        return bookDao.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookDao.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    @Override
    public Book updateBook(Long id, Book book) {
        return bookDao.update(id, book);
    }

    @Override
    public void deleteBook(Long id) {
        bookDao.deleteById(id);
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        return bookDao.findByAuthor(author);
    }

    @Override
    public List<Book> getBooksByCategory(String category) {
        return bookDao.findByCategory(category);
    }

    @Override
    public List<Book> getAvailableBooks() {
        return bookDao.findAvailableBooks();
    }

    @Override
    public Book issueBook(Long id, int quantity) {
        return bookDao.issueBook(id, quantity);
    }

    @Override
    public Book returnBook(Long id, int quantity) {
        return bookDao.returnBook(id, quantity);
    }
}
