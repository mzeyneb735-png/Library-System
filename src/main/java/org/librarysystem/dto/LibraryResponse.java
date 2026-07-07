package org.librarysystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.librarysystem.Enummm.BookGenreEnum;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LibraryResponse {
    private String name;
    private String author;
    private BookGenreEnum bookGenreEnum;
}