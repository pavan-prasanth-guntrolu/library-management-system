package com.project.library_management_system.services;

import com.project.library_management_system.dto.BookRequestDTO;
import com.project.library_management_system.dto.BookResponseDTO;
import com.project.library_management_system.entities.AuthorEntity;
import com.project.library_management_system.entities.BookEntity;
import com.project.library_management_system.exceptions.ResourceNotFoundException;
import com.project.library_management_system.repositories.AuthorRepository;
import com.project.library_management_system.repositories.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    private final AuthorRepository authorRepository;


    public BookEntity getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    @Transactional
    public BookResponseDTO createBook(BookRequestDTO requestDTO) {
        AuthorEntity author = authorRepository.findById(requestDTO.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));

        BookEntity book = new BookEntity();
        book.setTitle(requestDTO.getTitle());
        book.setIsbn(requestDTO.getIsbn());
        book.setPublishedDate(requestDTO.getPublishedDate());
        book.setAuthor(author);

        // Save
        BookEntity savedBook = bookRepository.save(book);

        return mapToResponseDTO(savedBook);
    }

    public List<BookResponseDTO> getAllBooks() {
//        List<BookEntity> books = bookRepository.findAll();
        List<BookEntity> books = bookRepository.findAllWithAuthors();
        return books.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private BookResponseDTO mapToResponseDTO(BookEntity book) {
        BookResponseDTO response = new BookResponseDTO();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setPublishedDate(book.getPublishedDate());

        // Handle potential null author
        if (book.getAuthor() != null) {
            response.setAuthorName(book.getAuthor().getName());
            response.setAuthorId(book.getAuthor().getId());
        }
        return response;
    }


}
