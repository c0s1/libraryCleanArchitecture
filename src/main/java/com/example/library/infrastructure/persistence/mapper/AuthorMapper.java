package com.example.library.infrastructure.persistence.mapper;

import com.example.library.domain.model.Author;
import com.example.library.infrastructure.persistence.entity.AuthorEntity;

public class AuthorMapper {

    public static Author toDomain(AuthorEntity entity){
        if(entity==null) return null;
        return new Author(
                entity.getId(),
                entity.getName(),
                entity.getNationality(),
                entity.getBirthDate()
        );
    }

    public static AuthorEntity toEntity(Author author){
        if(author==null) return null;
        return AuthorEntity.builder()
                .id(author.getId())
                .name(author.getName())
                .nationality(author.getNationality())
                .birthDate(author.getBirthDate())
                .build();
    }
}
