package com.example.library.application.service;

import com.example.library.domain.model.Author;
import com.example.library.domain.repository.AuthorRepository;
import com.example.library.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    public Author createAuthor(Author author){
        return authorRepository.save(author);
    }

    public Author getAuthorById(Long id){
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: "+id));
    }

    public List<Author> getAllAuthors(){
        return authorRepository.findAll();
    }

    public Author updateAuthor(Long id, Author updateAuthor){
        Author existingAuthor = getAuthorById(id);
        existingAuthor.setName(updateAuthor.getName());
        existingAuthor.setNationality(updateAuthor.getNationality());
        existingAuthor.setBirthDate(updateAuthor.getBirthDate());
        return authorRepository.save(existingAuthor);
    }

    public void deleteAuthor(Long id){
        if(authorRepository.findById(id).isEmpty()){
            throw new ResourceNotFoundException("Author not found with id: "+id);
        }
        authorRepository.deleteById(id);
    }
}
