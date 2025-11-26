package com.amagana.smartLibrary.books.web;

import com.amagana.smartLibrary.books.application.services.BookApplicationService;
import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.web.dto.BookRequest;
import com.amagana.smartLibrary.books.web.dto.BookResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/books")
public class BookController {

    private final BookApplicationService bookApplicationService;

    public BookController(BookApplicationService bookApplicationService) {
        this.bookApplicationService = bookApplicationService;
    }

    @PostMapping
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "add Book"),
    @ApiResponse(responseCode = "404", description = "Add book error")})
    public ResponseEntity<BookResponse> addBook(@RequestBody BookRequest bookRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookApplicationService.createBook(bookRequest));
    }
}
