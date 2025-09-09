package com.example.library.infrastructure.persistence.repository;

import com.example.library.infrastructure.persistence.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaAuthorRepository extends JpaRepository<AuthorEntity, Long> {
}
