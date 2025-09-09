package com.example.library.infrastructure.persistence.repository;

import com.example.library.infrastructure.persistence.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaBookRepository extends JpaRepository<BookEntity, Long> {
}
