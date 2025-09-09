package com.example.library.infrastructure.persistence.repository;

import com.example.library.domain.model.Author;
import com.example.library.domain.repository.AuthorRepository;
import com.example.library.infrastructure.persistence.entity.AuthorEntity;
import com.example.library.infrastructure.persistence.mapper.AuthorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AuthorRepositoryImpl implements AuthorRepository {
    private final JpaAuthorRepository jpaAuthorRepository;

    @Override
    public Author save(Author author){
        AuthorEntity entity = AuthorMapper.toEntity(author);
        AuthorEntity saved = jpaAuthorRepository.save(entity);
        return AuthorMapper.toDomain(saved);
    }

    @Override
    public Optional<Author> findById(Long id){
        return jpaAuthorRepository.findById(id)
                .map(AuthorMapper::toDomain);
    }

    @Override
    public List<Author> findAll(){
        return jpaAuthorRepository.findAll()
                .stream()
                .map(AuthorMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id){
        jpaAuthorRepository.deleteById(id);
    }
}
