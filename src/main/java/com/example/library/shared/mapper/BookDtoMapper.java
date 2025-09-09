package com.example.library.shared.mapper;

import com.example.library.domain.model.Author;
import com.example.library.domain.model.Book;
import com.example.library.shared.dto.BookDto;
import com.example.library.shared.dto.BookRequest;

public class BookDtoMapper {
    public static BookDto toDto(Book book) {
        if (book == null) return null;
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getPublicationYear(),
                book.getCategory(),
                AuthorDtoMapper.toDto(book.getAuthor())
        );
    }

    public static Book toDomain(BookRequest request, Author author) {
        if (request == null) return null;
        return new Book(
                null, // id se genera automáticamente
                request.getTitle(),
                request.getPublicationYear(),
                request.getCategory(),
                author
        );
    }
}
