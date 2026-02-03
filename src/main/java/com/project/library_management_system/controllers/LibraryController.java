package com.project.library_management_system.controllers;

import com.project.library_management_system.dto.BookRequestDTO;
import com.project.library_management_system.dto.BookResponseDTO;
import com.project.library_management_system.entities.AuthorEntity;
import com.project.library_management_system.entities.BookEntity;
import com.project.library_management_system.exceptions.ResourceNotFoundException;
import com.project.library_management_system.repositories.AuthorRepository;
import com.project.library_management_system.repositories.BookRepository;
import com.project.library_management_system.services.AuthorService;
import com.project.library_management_system.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/library")
@RequiredArgsConstructor
public class LibraryController {
    private final AuthorService authorService;
    private final BookService bookService;

    // --- Author Endpoints ---

    @PostMapping("/authors")
    public AuthorEntity createAuthor(@RequestBody AuthorEntity author) {
        return authorService.createAuthor(author);
    }

    @GetMapping("/authors")
    public List<AuthorEntity> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @GetMapping("/authors/{id}")
    public AuthorEntity getAuthorById(@PathVariable Long id) {
        // Simple implementation - no custom exception handling yet
        return authorService.getAuthorById(id);
    }

    // --- Book Endpoints ---

    @PostMapping("/books")
    public BookResponseDTO createBook(@RequestBody BookRequestDTO requestDTO) {
        return bookService.createBook(requestDTO);
    }

    @GetMapping("/books")
    public List<BookResponseDTO> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/books/{id}")
    public BookEntity getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @DeleteMapping("/books/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException exception){
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }
}
