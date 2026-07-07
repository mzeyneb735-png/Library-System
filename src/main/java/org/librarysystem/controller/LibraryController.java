package org.librarysystem.Controller;

import org.librarysystem.dto.LibraryRequest;
import org.librarysystem.dto.LibraryResponse;
import org.librarysystem.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;

    @PostMapping
    public ResponseEntity<LibraryResponse> addBook(@RequestBody LibraryRequest libraryRequest) {
        LibraryResponse responseDto = libraryService.addBook(libraryRequest);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LibraryResponse>> getBooks() {
        List<LibraryResponse> books = libraryService.getBooks();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LibraryResponse> updateBook(
            @PathVariable Long id,
            @RequestBody LibraryRequest libraryRequest) {
        LibraryResponse libraryResponse = libraryService.updateBook(id, libraryRequest);
        return new ResponseEntity<>(libraryResponse, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        libraryService.deleteBook(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}