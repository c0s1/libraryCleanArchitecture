package com.example.library.infrastructure.controller;

import com.example.library.application.service.BookService;
import com.example.library.domain.model.Author;
import com.example.library.domain.model.Book;
import com.example.library.domain.repository.AuthorRepository;
import com.example.library.shared.dto.BookDto;
import com.example.library.shared.dto.BookRequest;
import com.example.library.shared.mapper.BookDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final AuthorRepository authorRepository;

    @PostMapping
    public ResponseEntity<BookDto> createBook(@Valid @RequestBody BookRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + request.getAuthorId()));

        Book book = BookDtoMapper.toDomain(request, author);
        Book saved = bookService.createBook(book, request.getAuthorId());
        return ResponseEntity.ok(BookDtoMapper.toDto(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(BookDtoMapper.toDto(book));
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks() {
        List<BookDto> books = bookService.getAllBooks()
                .stream()
                .map(BookDtoMapper::toDto)
                .toList();
        return ResponseEntity.ok(books);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDto> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request
    ) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + request.getAuthorId()));

        Book updated = BookDtoMapper.toDomain(request, author);
        Book book = bookService.updateBook(id, updated);
        return ResponseEntity.ok(BookDtoMapper.toDto(book));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
