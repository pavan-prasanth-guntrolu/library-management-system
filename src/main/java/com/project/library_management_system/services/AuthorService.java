package com.project.library_management_system.services;

import com.project.library_management_system.entities.AuthorEntity;
import com.project.library_management_system.exceptions.ResourceNotFoundException;
import com.project.library_management_system.repositories.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorEntity createAuthor(AuthorEntity author) {
        return authorRepository.save(author);
    }

    public List<AuthorEntity> getAllAuthors() {
        return authorRepository.findAll();
    }

    public AuthorEntity getAuthorById(Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Author not found"+id));
    }
}
