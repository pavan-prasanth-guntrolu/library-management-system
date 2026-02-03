package com.project.library_management_system.entities;


import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.LifecycleState;

import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    private String email;

    @OneToMany(mappedBy = "author",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<BookEntity> books=new ArrayList<>();
}
