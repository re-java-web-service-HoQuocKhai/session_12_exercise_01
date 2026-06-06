package com.re.exercise_01;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private long idCounter = 1;

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book createBook(Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }

    public Optional<Book> updateBook(Long id, Book updatedInfo) {
        Optional<Book> existingBook = getBookById(id);
        if (existingBook.isPresent()) {
            Book book = existingBook.get();
            book.setTitle(updatedInfo.getTitle());
            book.setAuthor(updatedInfo.getAuthor());
            book.setPrice(updatedInfo.getPrice());
            return Optional.of(book);
        }
        return Optional.empty();
    }

    public boolean deleteBook(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}
