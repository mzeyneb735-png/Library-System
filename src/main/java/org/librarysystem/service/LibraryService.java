package org.librarysystem.service;

import org.librarysystem.dto.LibraryRequest;
import org.librarysystem.dto.LibraryResponse;
import java.util.List;

public interface LibraryService {

    LibraryResponse addBook(LibraryRequest libraryRequest);

    List<LibraryResponse> getBooks();

    LibraryResponse updateBook(Long id, LibraryRequest libraryRequest);

    void deleteBook(Long id);
}