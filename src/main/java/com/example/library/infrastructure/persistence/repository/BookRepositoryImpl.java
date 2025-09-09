package com.example.library.infrastructure.persistence.repository;

import com.example.library.domain.model.Book;
import com.example.library.domain.repository.BookRepository;
import com.example.library.infrastructure.persistence.entity.BookEntity;
import com.example.library.infrastructure.persistence.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BookRepositoryImpl implements BookRepository {

    private final JpaBookRepository jpaBookRepository;

    @Override
    public Book save(Book book) {
        BookEntity entity = BookMapper.toEntity(book);
        BookEntity saved = jpaBookRepository.save(entity);
        return BookMapper.toDomain(saved);
    }

    @Override
    public Optional<Book> findById(Long id) {
        return jpaBookRepository.findById(id)
                .map(BookMapper::toDomain);
    }

    @Override
    public List<Book> findAll() {
        return jpaBookRepository.findAll()
                .stream()
                .map(BookMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaBookRepository.deleteById(id);
    }
}
