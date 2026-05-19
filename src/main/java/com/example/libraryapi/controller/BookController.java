package com.example.libraryapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.libraryapi.model.Book;
import com.example.libraryapi.repository.BookRepository;

@RestController
@RequestMapping("/books")

public class BookController {

    private final BookRepository repository;

    public BookController(BookRepository repository) {
        this.repository = repository;
    }

    // GET all books
    @GetMapping
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    // POST add book
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return repository.save(book);
    }

    // PUT update book
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,
                           @RequestBody Book updatedBook) {

        Book book = repository.findById(id).orElseThrow();

        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setPrice(updatedBook.getPrice());

        return repository.save(book);
    }

    // DELETE book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {

        repository.deleteById(id);

        return "Book deleted successfully";
    }
}