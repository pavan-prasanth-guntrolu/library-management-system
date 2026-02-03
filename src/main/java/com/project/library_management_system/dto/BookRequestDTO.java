package com.project.library_management_system.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookRequestDTO {
    private String title;
    private String isbn;
    private LocalDate publishedDate;
    private Long authorId; // We send ID, not the full Author object
}
