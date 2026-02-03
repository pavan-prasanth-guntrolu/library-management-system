package com.project.library_management_system.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookResponseDTO {
    private Long id;
    private String title;
    private String isbn;
    private LocalDate publishedDate;

    // Flattened data: Easier for frontend to consume
    private String authorName;
    private Long authorId;
}
