package com.example.BookApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.BookApplication.Entity.Book;

import com.example.BookApplication.Repository.BookRepository;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    public Book addBook(Book book) {
        // Logic to save the book to the database
        // This is a placeholder implementation
        return bookRepository.save(book);
    }

    public Book getBookByName(String name) {
        // Logic to retrieve a book by its name from the database
        // This is a placeholder implementation
        return bookRepository.findBookByTitle(name);
    }

    public Book updateBook(Book book) {
        // Logic to update a book in the database
        // This is a placeholder implementation
        return bookRepository.save(book);
    }

    public Book deleteBook(Integer id) {
        // Logic to delete a book from the database
        // This is a placeholder implementation
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null) {
            bookRepository.delete(book);
        }
        return book;
    }
}