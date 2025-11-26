package com.amagana.smartLibrary.books.infrastructure.batch;

import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.application.services.CreateOrUpdateBookUseCase;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
public class BookItemWriter implements ItemWriter<BookCommand> {

    private final CreateOrUpdateBookUseCase useCase;

    public BookItemWriter(CreateOrUpdateBookUseCase useCase) {
        this.useCase = useCase;
    }


    @Override
    public void write(Chunk<? extends BookCommand> chunk) throws Exception {
         for (BookCommand command : chunk) {
             useCase.handle(command);
         }
    }
}
