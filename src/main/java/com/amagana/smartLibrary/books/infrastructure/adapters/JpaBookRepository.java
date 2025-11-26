package com.amagana.smartLibrary.books.infrastructure.adapters;

import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.domain.model.BookId;
import com.amagana.smartLibrary.books.domain.repository.BookRepository;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntity;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntityRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
@Repository
public class JpaBookRepository implements BookRepository {

    private final BookEntityRepository bookEntityRepository;
    private final BookMapperAdapter bookMapperAdapter;

    public JpaBookRepository(BookEntityRepository bookEntityRepository, BookMapperAdapter bookMapperAdapter) {
        this.bookEntityRepository = bookEntityRepository;
        this.bookMapperAdapter = bookMapperAdapter;
    }

    @Override
    public Optional<Book> findById(BookId id) {
        return bookEntityRepository.findById(id.id()).map(bookMapperAdapter::toBook);
    }

    @Override
    public Book save(Book book) {
        BookEntity entity = new BookEntity(book.getId().id(), book.getTitle(), book.getAuthor(), book.getDescription(),
                book.getCategory(),null, book.getStock(), book.getPrice(), book.getFormat(),
                LocalDateTime.now(), LocalDateTime.now());
        System.out.println(entity);
        bookEntityRepository.save(entity);
        return book;
    }


}
