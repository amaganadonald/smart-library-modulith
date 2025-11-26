package com.amagana.smartLibrary.books.infrastructure.batch;

import com.amagana.smartLibrary.books.application.BookCommand;
import jakarta.annotation.Nonnull;
import org.springframework.batch.item.ItemProcessor;

import java.time.LocalDateTime;

public class BookItemProcessor implements ItemProcessor<BookJsonDto, BookCommand> {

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
