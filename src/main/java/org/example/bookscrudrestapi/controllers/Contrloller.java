package org.example.bookscrudrestapi.controllers;

import org.example.bookscrudrestapi.Entity.Books;
import org.example.bookscrudrestapi.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
public class Contrloller {
    // This class can be used to define REST endpoints for the Books CRUD application.
    // You can add methods here to handle HTTP requests (GET, POST, PUT, DELETE) for book resources.

    BookService bookService;
    @Autowired
    public Contrloller(BookService bookService) {
        this.bookService = bookService;
    }
    @GetMapping("/api/hello")
    public String hello() {
        return "Hello, welcome to the Books CRUD REST API!";
    }
    @GetMapping("/api/books")
    public List<Books> findAll() {
        // This method can be used to retrieve all books from the database.
        // You can call the BookService to get the list of books.
        return bookService.findAll();
    }
    @GetMapping("/api/books/{id}")
    public Books findById(@PathVariable int id) {
        // This method can be used to retrieve a book by its ID.
        // You can call the BookService to get the book by ID.
        return bookService.findById(id);
    }
    @PostMapping("/api/books")
    public Books save(@RequestBody Books book) {
        // This method can be used to save a new book or update an existing book.
        // You can call the BookService to save the book.
        return bookService.AddBookOrUpdate(book);
    }
    @PutMapping("/api/books")
    public Books update(@RequestBody Books book) {
        // This method can be used to update an existing book.
        // You can call the BookService to update the book.
        return bookService.Update(book);
    }
    @DeleteMapping("/api/books/{id}")
    public void deleteById(@PathVariable int id) {
        // This method can be used to delete a book by its ID.
        // You can call the BookService to delete the book.
        bookService.deleteById(id);
    }
}
