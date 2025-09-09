package com.example.library.shared.mapper;

import com.example.library.domain.model.Author;
import com.example.library.shared.dto.AuthorDto;
import com.example.library.shared.dto.AuthorRequest;

public class AuthorDtoMapper {
    public static AuthorDto toDto(Author author) {
        if (author == null) return null;
        return new AuthorDto(
                author.getId(),
                author.getName(),
                author.getNationality(),
                author.getBirthDate()
        );
    }

    public static Author toDomain(AuthorRequest request) {
        if (request == null) return null;
        return new Author(
                null, // id se genera automáticamente
                request.getName(),
                request.getNationality(),
                request.getBirthDate()
        );
    }
}
