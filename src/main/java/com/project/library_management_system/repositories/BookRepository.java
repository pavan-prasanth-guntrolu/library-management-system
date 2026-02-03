package com.project.library_management_system.repositories;


import com.project.library_management_system.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity,Long> {
    List<BookEntity> findByTitleContaining(String title);
    List<BookEntity> findByPublishedDateAfter(LocalDate date);
    List<BookEntity> findByAuthor(Long authorId);

    @Query("SELECT b FROM Book b JOIN FETCH b.author")
    List<BookEntity> findAllWithAuthors();
}
