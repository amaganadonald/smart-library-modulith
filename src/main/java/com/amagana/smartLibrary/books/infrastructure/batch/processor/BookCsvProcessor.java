package com.amagana.smartLibrary.books.infrastructure.batch.processor;

import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.infrastructure.batch.BookJsonDto;
import jakarta.annotation.Nonnull;
import org.springframework.batch.item.ItemProcessor;

public class BookCsvProcessor implements ItemProcessor<BookJsonDto, BookCommand> {

    @Override
    public BookCommand process(@Nonnull BookJsonDto bookJsonDto) throws Exception {
        return new BookCommand(
                bookJsonDto.id,
                bookJsonDto.title,
                bookJsonDto.author,
                bookJsonDto.description,
                bookJsonDto.category,
                bookJsonDto.isbn,
                bookJsonDto.stock,
                bookJsonDto.price,
                bookJsonDto.format,
                bookJsonDto.createdAt,
                bookJsonDto.updatedAt
        );
    }
}
