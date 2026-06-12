package com.assessment.bookservice.controller;

import com.assessment.bookservice.dto.BookRequest;
import com.assessment.bookservice.exception.ApiResponse;
import com.assessment.bookservice.model.Book;
import com.assessment.bookservice.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks() {
        return ResponseEntity.ok(
                ApiResponse.success(bookService.getAllBooks(),
                        "Books retrieved successfully")
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(bookService.getBookById(id),
                        "Book retrieved successfully")
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(@Valid @RequestBody BookRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(bookService.createBook(request),
                        "Book created successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(@PathVariable Long id,
                                                        @Valid @RequestBody BookRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(bookService.updateBook(id, request),
                        "Book updated successfully")
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> partialUpdateBook(@PathVariable Long id,
                                                               @RequestBody BookRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success(bookService.partialUpdateBook(id, request),
                        "Book partially updated successfully")
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(
                ApiResponse.success(null, "Book deleted successfully")
        );
    }
}