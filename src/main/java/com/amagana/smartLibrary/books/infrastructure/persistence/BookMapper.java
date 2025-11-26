package com.amagana.smartLibrary.books.infrastructure.persistence;


import com.amagana.smartLibrary.books.domain.model.Book;
import com.amagana.smartLibrary.books.web.dto.BookRequest;
import com.amagana.smartLibrary.books.web.dto.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookMapper instance = Mappers.getMapper(BookMapper.class);

    Book toBook(BookRequest bookRequest);

    BookResponse toBookResponse(Book book);
}
