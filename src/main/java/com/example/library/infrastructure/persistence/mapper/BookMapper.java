package com.example.library.infrastructure.persistence.mapper;

import com.example.library.domain.model.Book;
import com.example.library.infrastructure.persistence.entity.BookEntity;

public class BookMapper {

    public static Book toDomain(BookEntity entity){
        if(entity==null) return null;
        return new Book(
                entity.getId(),
                entity.getTitle(),
                entity.getPublicationYear(),
                entity.getCategory(),
                AuthorMapper.toDomain(entity.getAuthor())
        );
    }

    public static BookEntity toEntity(Book book){
        if(book == null) return null;
        return BookEntity.builder()
                .id(book.getId())
                .title(book.getTitle())
                .publicationYear(book.getPublicationYear())
                .category(book.getCategory())
                .author(AuthorMapper.toEntity(book.getAuthor()))
                .build();

    }
}
