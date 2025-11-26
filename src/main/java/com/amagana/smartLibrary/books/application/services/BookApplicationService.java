package com.amagana.smartLibrary.books.application.services;

import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.domain.repository.BookRepository;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookMapper;
import com.amagana.smartLibrary.books.web.dto.BookRequest;
import com.amagana.smartLibrary.books.web.dto.BookResponse;
import com.amagana.smartLibrary.shared.annotations.UseCase;
import jakarta.transaction.Transactional;

@UseCase
public class BookApplicationService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookApplicationService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    @Transactional
    public BookResponse createBook(BookRequest bookRequest) {
        Book book = bookRepository.save(bookMapper.toBook(bookRequest));
        return bookMapper.toBookResponse(book);
    }
}
