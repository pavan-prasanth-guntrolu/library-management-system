package com.project.library_management_system.dto;

import lombok.Data;

import java.util.List;

@Data
public class AuthorDTO {
    private Long id;
    private String name;
    private String email;
    // We can choose to return just book titles or IDs, not full Book objects
    private List<String> bookTitles;
}
