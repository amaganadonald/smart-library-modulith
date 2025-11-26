package com.amagana.smartLibrary.books.application.services;

import com.amagana.smartLibrary.books.application.BookCommand;

public interface CreateOrUpdateBookUseCase {
    void handle(BookCommand command);
}
