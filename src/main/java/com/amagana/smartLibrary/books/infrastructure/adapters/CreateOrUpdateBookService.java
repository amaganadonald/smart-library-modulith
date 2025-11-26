package com.amagana.smartLibrary.books.infrastructure.adapters;


import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.application.services.CreateOrUpdateBookUseCase;
import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.domain.model.BookFormat;
import com.amagana.smartLibrary.books.domain.model.Isbn;
import com.amagana.smartLibrary.books.domain.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateOrUpdateBookService implements CreateOrUpdateBookUseCase {

    private final BookRepository bookRepository;

    public CreateOrUpdateBookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void handle(BookCommand cmd) {
        Book book = new Book(
                cmd.title(),
                cmd.author(),
                cmd.description(),
                cmd.category(),
                new Isbn(cmd.isbn()),
                cmd.stock(),
                cmd.price(),
                BookFormat.valueOf(cmd.format()),
                cmd.createdAt(),
                cmd.updatedAt()
        );

        bookRepository.save(book);
    }
}
