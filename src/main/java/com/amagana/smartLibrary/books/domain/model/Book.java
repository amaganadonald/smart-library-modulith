package com.amagana.smartLibrary.books.domain.model;

import org.springframework.util.Assert;

import java.time.LocalDateTime;

public class Book {
    private BookId id;
    private String title;
    private String author;
    private String description;
    private String category;
    private Isbn isbn;
    private int stock;
    private double price;
    private BookFormat format;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Book(String title, String author, String description, String category, Isbn isbn, int stock, double price, BookFormat format, LocalDateTime createdAt, LocalDateTime updatedAt) {
        Assert.notNull(title, "title must not be  null");
        Assert.notNull(isbn, "isbn must not be null");
        this.id = new BookId();
        this.title = title;
        this.author = author;
        this.description = description;
        this.category = category;
        this.isbn = isbn;
        this.stock = stock;
        this.price = price;
        this.format = format;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public BookId getId() {
        return id;
    }

    public void setId(BookId id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Isbn getIsbn() {
        return isbn;
    }

    public void setIsbn(Isbn isbn) {
        this.isbn = isbn;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public BookFormat getFormat() {
        return format;
    }

    public void setFormat(BookFormat format) {
        this.format = format;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                ", isbn=" + isbn +
                ", stock=" + stock +
                ", price=" + price +
                ", format=" + format +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
