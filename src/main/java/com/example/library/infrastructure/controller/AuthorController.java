package com.example.library.infrastructure.controller;

import com.example.library.application.service.AuthorService;
import com.example.library.domain.model.Author;
import com.example.library.shared.dto.AuthorDto;
import com.example.library.shared.dto.AuthorRequest;
import com.example.library.shared.mapper.AuthorDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorDto> createAuthor(@Valid @RequestBody AuthorRequest request) {
        Author author = AuthorDtoMapper.toDomain(request);
        Author saved = authorService.createAuthor(author);
        return ResponseEntity.ok(AuthorDtoMapper.toDto(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDto> getAuthorById(@PathVariable Long id) {
        Author author = authorService.getAuthorById(id);
        return ResponseEntity.ok(AuthorDtoMapper.toDto(author));
    }

    @GetMapping
    public ResponseEntity<List<AuthorDto>> getAllAuthors() {
        List<AuthorDto> authors = authorService.getAllAuthors()
                .stream()
                .map(AuthorDtoMapper::toDto)
                .toList();
        return ResponseEntity.ok(authors);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorDto> updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody AuthorRequest request
    ) {
        Author updated = AuthorDtoMapper.toDomain(request);
        Author author = authorService.updateAuthor(id, updated);
        return ResponseEntity.ok(AuthorDtoMapper.toDto(author));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
