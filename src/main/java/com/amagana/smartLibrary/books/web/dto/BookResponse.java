package com.amagana.smartLibrary.books.web.dto;

import com.amagana.smartLibrary.books.domain.model.BookFormat;
import com.amagana.smartLibrary.books.domain.model.BookId;
import com.amagana.smartLibrary.books.domain.model.Isbn;

import java.time.LocalDateTime;

public record BookResponse(BookId id, String title, String author, String description, String category,
        Isbn isbn, int stock, double price, BookFormat format, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
