package com.example.librarysecurity.service;

import com.example.librarysecurity.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(100);

    public BookService() {
        // Seed some data
        save(new Book(null, "Effective Java", "Joshua Bloch", "978-0134685991", true));
        save(new Book(null, "Clean Code", "Robert C. Martin", "978-0132350884", true));
        save(new Book(null, "Spring in Action", "Craig Walls", "978-1617294945", true));
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book save(Book book) {
        if (book.getId() == null) book.setId(idGen.incrementAndGet());
        books.put(book.getId(), book);
        return book;
    }

    public Book update(Long id, Book book) {
        book.setId(id);
        books.put(id, book);
        return book;
    }

    public void delete(Long id) {
        books.remove(id);
    }
}
