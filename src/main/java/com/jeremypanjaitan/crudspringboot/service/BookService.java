package com.jeremypanjaitan.crudspringboot.service;

import com.jeremypanjaitan.crudspringboot.model.Book;
import com.jeremypanjaitan.crudspringboot.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Get all books from the database
     */
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * Get a book by ID
     */
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    /**
     * Save a new book or update an existing one
     * Business logic: Validate that ISBN is unique for new books
     */
    public Book saveBook(Book book) {
        // Validate ISBN uniqueness for new books
        if (book.getId() == null) {
            Optional<Book> existingBook = bookRepository.findByIsbn(book.getIsbn());
            if (existingBook.isPresent()) {
                throw new IllegalArgumentException("Book with ISBN " + book.getIsbn() + " already exists");
            }
        }
        return bookRepository.save(book);
    }

    /**
     * Update an existing book
     * Business logic: Ensure the book exists and validate ISBN uniqueness
     */
    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));

        // Check if ISBN is being changed and if new ISBN already exists
        if (!book.getIsbn().equals(bookDetails.getIsbn())) {
            Optional<Book> existingBook = bookRepository.findByIsbn(bookDetails.getIsbn());
            if (existingBook.isPresent() && !existingBook.get().getId().equals(id)) {
                throw new IllegalArgumentException("Book with ISBN " + bookDetails.getIsbn() + " already exists");
            }
        }

        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setIsbn(bookDetails.getIsbn());
        book.setPublishedDate(bookDetails.getPublishedDate());

        return bookRepository.save(book);
    }

    /**
     * Delete a book by ID
     */
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new IllegalArgumentException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
}
