package com.example.librarysecurity.controller;

import com.example.librarysecurity.model.Book;
import com.example.librarysecurity.model.Reservation;
import com.example.librarysecurity.service.BookService;
import com.example.librarysecurity.service.ReservationService;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class BookController {

    private final BookService bookService;
    private final ReservationService reservationService;

    public BookController(BookService bookService, ReservationService reservationService) {
        this.bookService = bookService;
        this.reservationService = reservationService;
    }

    // Public
    @GetMapping("/books/public")
    public List<Book> publicBooks() {
        return bookService.findAll().stream().map(b ->
            new Book(b.getId(), b.getTitle(), b.getAuthor(), b.getIsbn(), b.isAvailable())
        ).toList();
    }

    // Student
    @GetMapping("/books")
    @PreAuthorize("hasAnyRole('STUDENT','LIBRARIAN','ADMIN')")
    public List<Book> allBooks() {
        return bookService.findAll();
    }

    @GetMapping("/books/{id}")
    @PostAuthorize("returnObject != null")
    @PreAuthorize("hasAnyRole('STUDENT','LIBRARIAN','ADMIN')")
    public Book getBook(@PathVariable Long id) {
        return bookService.findById(id).orElse(null);
    }

    @PostMapping("/books/{id}/reserve")
    @PreAuthorize("hasAnyRole('STUDENT','LIBRARIAN','ADMIN')")
    public Reservation reserve(@PathVariable Long id, Authentication auth) {
        return reservationService.create(id, auth.getName());
    }

    // Librarian
    @PostMapping("/books")
    @PreAuthorize("hasAnyRole('LIBRARIAN','ADMIN')")
    public Book add(@RequestBody Book book) {
        return bookService.save(book);
    }

    @PutMapping("/books/{id}")
    @PreAuthorize("hasAnyRole('LIBRARIAN','ADMIN')")
    public Book update(@PathVariable Long id, @RequestBody Book book) {
        return bookService.update(id, book);
    }

    @GetMapping("/reservations")
    @PreAuthorize("hasAnyRole('LIBRARIAN','ADMIN')")
    public List<Reservation> reservations() {
        return reservationService.findAll();
    }

    @PostMapping("/reservations/{id}/approve")
    @PreAuthorize("hasAnyRole('LIBRARIAN','ADMIN')")
    public Reservation approve(@PathVariable Long id, @RequestParam(defaultValue = "true") boolean approve) {
        return reservationService.approve(id, approve);
    }
}
