package com.project.library_management_system;

import com.project.library_management_system.entities.AuthorEntity;
import com.project.library_management_system.entities.BookEntity;
import com.project.library_management_system.repositories.AuthorRepository;
import com.project.library_management_system.repositories.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.Arrays;

@SpringBootApplication
public class LibraryManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryManagementSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner dataLoader(AuthorRepository authorRepo, BookRepository bookRepo) {
		return args -> {
			// Create 3 Authors
			AuthorEntity a1 = new AuthorEntity(null, "Robert Martin", "unclebob@example.com", null);
			AuthorEntity a2 = new AuthorEntity(null, "Joshua Bloch", "joshua@example.com", null);
			AuthorEntity a3 = new AuthorEntity(null, "Martin Fowler", "martin@example.com", null);

			authorRepo.saveAll(Arrays.asList(a1, a2, a3));

			// Create 3 Books, one for each author
			BookEntity b1 = new BookEntity(null, "Clean Code", "978-0132350884", LocalDate.now(), a1);
			BookEntity b2 = new BookEntity(null, "Effective Java", "978-0134685991", LocalDate.now(), a2);
			BookEntity b3 = new BookEntity(null, "Refactoring", "978-0201485677", LocalDate.now(), a3);

			bookRepo.saveAll(Arrays.asList(b1, b2, b3));
		};
	}

}
