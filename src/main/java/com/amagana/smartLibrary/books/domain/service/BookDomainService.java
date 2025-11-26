package com.amagana.smartLibrary.books.domain.service;

import com.amagana.smartLibrary.books.domain.model.Book;

public class BookDomainService {

    public boolean canPublished(Book book) {
        return !book.getTitle().isEmpty() && !book.getAuthor().isEmpty();
    }
}
