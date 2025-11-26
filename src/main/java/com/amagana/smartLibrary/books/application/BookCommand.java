package com.amagana.smartLibrary.books.application;

import java.time.LocalDateTime;

public record BookCommand(long id, String title, String author, String description, String category, String isbn, int stock,
                          double price, String format, LocalDateTime createdAt, LocalDateTime updatedAt) {

}

