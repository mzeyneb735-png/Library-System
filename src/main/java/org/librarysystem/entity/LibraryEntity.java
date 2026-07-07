package org.librarysystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.librarysystem.Enummm.BookGenreEnum;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "library")
public class LibraryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String author;

    @Enumerated(EnumType.STRING)
    private BookGenreEnum bookGenreEnum;
}