package com.amagana.smartLibrary.books.infrastructure.batch.reader;


import com.amagana.smartLibrary.books.infrastructure.batch.BookJsonDto;
import jakarta.annotation.Nonnull;
import org.springframework.batch.item.*;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.core.io.Resource;
import org.springframework.validation.BindException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class BookCsvReader implements ItemReader<BookJsonDto>, ItemStream, FieldSetMapper<BookJsonDto> {

    private final FlatFileItemReader<BookJsonDto> delegate;
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public BookCsvReader(Resource resource) {
        this.delegate = new FlatFileItemReader<>();
        this.delegate.setResource(resource);
        this.delegate.setLinesToSkip(1);
        this.delegate.setLineMapper(lineMapper());
    }

    @Override
    public BookJsonDto read() throws Exception {
        return delegate.read();
    }

    @Override
    public void open(ExecutionContext executionContext) throws ItemStreamException {
        delegate.open(executionContext);
    }

    @Override
    public void update(ExecutionContext executionContext) throws ItemStreamException {
        delegate.update(executionContext);
    }

    @Override
    public void close() throws ItemStreamException {
        delegate.close();
    }
    /**
     * PRIVATE mapper method.
     * Converts a CSV line -> BookJsonDto using Spring Batch utilities.
     */

    private LineMapper<BookJsonDto> lineMapper() {
        DefaultLineMapper<BookJsonDto> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
        lineTokenizer.setDelimiter(",");
        lineTokenizer.setStrict(false);
        lineTokenizer.setNames("id","title","author","description","category","isbn","stock","price","format","createdAt","updatedAt");
        lineMapper.setLineTokenizer(lineTokenizer);
        lineMapper.setFieldSetMapper(this);
        return lineMapper;
    }

    @Override
    public BookJsonDto mapFieldSet(@Nonnull FieldSet fieldSet) throws BindException {
        BookJsonDto dto = new BookJsonDto();
        dto.setId(fieldSet.readLong("id"));
        dto.setTitle(fieldSet.readString("title"));
        dto.setAuthor(fieldSet.readString("author"));
        dto.setDescription(fieldSet.readString("description"));
        dto.setCategory(fieldSet.readString("category"));
        dto.setIsbn(fieldSet.readString("isbn"));
        dto.setStock(fieldSet.readInt("stock"));
        dto.setFormat(fieldSet.readString("format"));
        dto.setCreatedAt(LocalDateTime.parse(fieldSet.readString("createdAt"), formatter));
        dto.setUpdatedAt(LocalDateTime.parse(fieldSet.readString("updatedAt"), formatter));

        return dto;
    }
}
