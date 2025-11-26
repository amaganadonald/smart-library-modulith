package com.amagana.smartLibrary.books.domain.repository;


import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.domain.model.BookId;

import java.util.Optional;

public interface BookRepository {

    Optional<Book> findById(BookId id);
    Book save(Book book);
}
