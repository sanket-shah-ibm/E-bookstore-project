package org.ibm.bookworm.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.ibm.bookworm.entity.Book;
import org.ibm.bookworm.entity.CustomerOrder;
import org.ibm.bookworm.exception.ApiException;
import org.ibm.bookworm.repository.BookRepository;
import org.ibm.bookworm.repository.OrderRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    record BookRequest(
            @NotBlank String title,
            @NotBlank String author,
            @NotBlank @Size(max = 1500) String description,
            @NotBlank String category,
            @NotBlank String format,
            @NotBlank String language,
            @NotNull @DecimalMin("0.0") BigDecimal price,
            String coverUrl,
            @Min(0) int stock,
            @NotBlank String section) {}

    record StatusRequest(@NotBlank String status) {}

    private static final Set<String> STATUSES = Set.of("PLACED", "SHIPPED", "DELIVERED", "CANCELLED");
    private final BookRepository books;
    private final OrderRepository orders;

    public AdminController(BookRepository books, OrderRepository orders) {
        this.books = books;
        this.orders = orders;
    }

    @GetMapping("/books")
    List<Book> books() {
        return books.findAll();
    }

    @PostMapping("/books")
    @ResponseStatus(HttpStatus.CREATED)
    Book createBook(@Valid @RequestBody BookRequest request) {
        return books.save(copy(new Book(), request));
    }

    @PutMapping("/books/{id}")
    Book updateBook(@PathVariable UUID id, @Valid @RequestBody BookRequest request) {
        Book book = books.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Book not found"));
        return books.save(copy(book, request));
    }

    @DeleteMapping("/books/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteBook(@PathVariable UUID id) {
        Book book = books.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Book not found"));
        try {
            books.delete(book);
            books.flush();
        } catch (DataIntegrityViolationException exception) {
            throw new ApiException(HttpStatus.CONFLICT, "This book is used by a cart or order. Set its stock to 0 instead.");
        }
    }

    @GetMapping("/orders")
    List<Map<String, Object>> orders() {
        return orders.findAllByOrderByCreatedAtDesc().stream().map(this::orderDto).toList();
    }

    @PatchMapping("/orders/{id}/status")
    Map<String, Object> updateStatus(@PathVariable UUID id, @Valid @RequestBody StatusRequest request) {
        String status = request.status().toUpperCase();
        if (!STATUSES.contains(status)) throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid order status");
        CustomerOrder order = orders.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Order not found"));
        order.setStatus(status);
        return orderDto(orders.save(order));
    }

    private Book copy(Book book, BookRequest request) {
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setDescription(request.description());
        book.setCategory(request.category());
        book.setFormat(request.format());
        book.setLanguage(request.language());
        book.setPrice(request.price());
        book.setCoverUrl(request.coverUrl() == null ? "" : request.coverUrl());
        book.setStock(request.stock());
        book.setSection(request.section());
        return book;
    }

    private Map<String, Object> orderDto(CustomerOrder order) {
        return Map.ofEntries(
                Map.entry("id", order.getId()),
                Map.entry("orderNumber", order.getOrderNumber()),
                Map.entry("customerName", order.getUser().getName()),
                Map.entry("customerEmail", order.getUser().getEmail()),
                Map.entry("status", order.getStatus()),
                Map.entry("shippingAddress", order.getShippingAddress()),
                Map.entry("total", order.getTotalAmount()),
                Map.entry("createdAt", order.getCreatedAt()),
                Map.entry("items", order.getItems().stream().map(item -> Map.of(
                        "bookId", item.getBook().getId(),
                        "title", item.getTitle(),
                        "quantity", item.getQuantity())).toList()));
    }
}
