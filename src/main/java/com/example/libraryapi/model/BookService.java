package com.example.libraryapi.service; // <-- Пакетті өзгерттік.

import com.example.libraryapi.model.Book; // <-- Импортты өзгерттік.
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public BookService() {
        // Бастапқы кітаптарды қосу
        books.add(new Book(counter.incrementAndGet(), "Абай жолы", "Мұхтар Әуезов", 1942));
        books.add(new Book(counter.incrementAndGet(), "Қараш-Қараш", "Шыңғыс Айтматов", 1961));
    }

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(Long id) {
        return books.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    public Book save(Book book) {
        book.setId(counter.incrementAndGet());
        books.add(book);
        return book;
    }

    public Optional<Book> update(Long id, Book bookDetails) {
        return findById(id).map(existingBook -> {
            existingBook.setTitle(bookDetails.getTitle());
            existingBook.setAuthor(bookDetails.getAuthor());
            existingBook.setYear(bookDetails.getYear());
            return existingBook;
        });
    }

    public boolean deleteById(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}