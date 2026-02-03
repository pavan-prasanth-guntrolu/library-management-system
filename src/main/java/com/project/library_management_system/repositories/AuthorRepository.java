package com.project.library_management_system.repositories;

import com.project.library_management_system.entities.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorEntity,Long> {
    List<AuthorEntity> findByNameContaining(String name);
}
