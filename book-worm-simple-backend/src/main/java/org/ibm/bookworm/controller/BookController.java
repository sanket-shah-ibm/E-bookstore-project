package org.ibm.bookworm.controller;

import org.ibm.bookworm.entity.Book;
import org.ibm.bookworm.exception.ApiException;
import org.ibm.bookworm.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository books;

    public BookController(BookRepository books) {
        this.books = books;
    }

    @GetMapping
    public List<Book> list(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category
    ) {
        String normalizedSearch = normalize(search);
        String normalizedCategory = normalize(category);

        return books.findAll()
                .stream()
                .filter(book ->
                        normalizedSearch == null
                                || book.getTitle()
                                    .toLowerCase(Locale.ROOT)
                                    .contains(normalizedSearch)
                                || book.getAuthor()
                                    .toLowerCase(Locale.ROOT)
                                    .contains(normalizedSearch)
                )
                .filter(book ->
                        normalizedCategory == null
                                || book.getCategory()
                                    .equalsIgnoreCase(normalizedCategory)
                )
                .toList();
    }

    @GetMapping("/{id}")
    public Book one(@PathVariable UUID id) {
        return books.findById(id)
                .orElseThrow(() ->
                        new ApiException(
                                HttpStatus.NOT_FOUND,
                                "Book not found"
                        )
                );
    }

    @GetMapping("/{id}/related")
    public List<Book> related(@PathVariable UUID id) {
        Book book = one(id);

        return books.findTop3ByCategoryAndIdNot(
                book.getCategory(),
                book.getId()
        );
    }

    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim().toLowerCase(Locale.ROOT);
    }
}