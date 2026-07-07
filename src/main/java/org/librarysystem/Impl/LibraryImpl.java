package org.librarysystem.Impl;

import lombok.RequiredArgsConstructor;
import org.librarysystem.Repository.LibraryRepository;
import org.librarysystem.dto.LibraryRequest;
import org.librarysystem.dto.LibraryResponse;
import org.librarysystem.entity.LibraryEntity;
import org.librarysystem.Enummm.BookGenreEnum;
import org.librarysystem.service.LibraryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryImpl implements LibraryService {

    private final LibraryRepository libraryRepository;

    @Override
    public LibraryResponse addBook(LibraryRequest libraryRequest) {
        LibraryEntity entity = new LibraryEntity();
        entity.setName(libraryRequest.getName());
        entity.setAuthor(libraryRequest.getAuthor());
        entity.setBookGenreEnum(libraryRequest.getBookGenreEnum());

        LibraryEntity saved = libraryRepository.save(entity);

        return new LibraryResponse(saved.getName(), saved.getAuthor(), saved.getBookGenreEnum());
    }

    @Override
    public List<LibraryResponse> getBooks() {
        return libraryRepository.findAll()
                .stream()
                .map(e -> new LibraryResponse(e.getName(), e.getAuthor(), e.getBookGenreEnum()))
                .toList();
    }

    @Override
    public LibraryResponse updateBook(Long id, LibraryRequest libraryRequest) {
        LibraryEntity entity = libraryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        entity.setName(libraryRequest.getName());
        entity.setAuthor(libraryRequest.getAuthor());
        entity.setBookGenreEnum(libraryRequest.getBookGenreEnum());

        LibraryEntity updated = libraryRepository.save(entity);

        return new LibraryResponse(updated.getName(), updated.getAuthor(), updated.getBookGenreEnum());
    }

    @Override
    public void deleteBook(Long id) {
        libraryRepository.deleteById(id);
    }
}