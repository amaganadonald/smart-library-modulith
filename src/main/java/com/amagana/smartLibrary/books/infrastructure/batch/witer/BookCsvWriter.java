package com.amagana.smartLibrary.books.infrastructure.batch.witer;

import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.infrastructure.adapters.BookMapperAdapter;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntity;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntityRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.data.RepositoryItemWriter;


public class BookCsvWriter implements ItemWriter<BookCommand> {

    private final RepositoryItemWriter<BookEntity> delegate;
    private final BookMapperAdapter bookMapperAdapter;

    public BookCsvWriter(BookEntityRepository bookEntityRepository, BookMapperAdapter bookMapperAdapter) {
        this.bookMapperAdapter = bookMapperAdapter;
        this.delegate = new RepositoryItemWriter<>();
        this.delegate.setRepository(bookEntityRepository);
        this.delegate.setMethodName("save");
    }

    @Override
    public void write(Chunk<? extends BookCommand> chunk) throws Exception {
        // 1. Transformer chunk<BookCommand> → chunk<BookEntity>
        Chunk<BookEntity> entityChunk = new Chunk<>();
        for (BookCommand cmd : chunk) {
            entityChunk.add(bookMapperAdapter.bookCommandToBookEntity(cmd));
        }

        // 2. Déléguer l'écriture
        delegate.write(entityChunk);
    }
}
