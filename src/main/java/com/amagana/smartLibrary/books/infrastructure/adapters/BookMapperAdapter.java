package com.amagana.smartLibrary.books.infrastructure.adapters;

import com.amagana.smartLibrary.books.application.BookCommand;
import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.infrastructure.persistence.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = UuidMapper.class)
public interface BookMapperAdapter {

    BookMapperAdapter instance = Mappers.getMapper(BookMapperAdapter.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isbn", ignore = true)
    BookEntity toBookEntity(Book book);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isbn", ignore = true)
    Book toBook(BookEntity bookEntity);

    @Mapping(target = "id", source = "id")
    BookEntity bookCommandToBookEntity(BookCommand bookCommand);
}
