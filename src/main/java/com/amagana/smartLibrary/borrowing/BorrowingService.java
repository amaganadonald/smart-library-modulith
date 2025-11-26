package com.amagana.smartLibrary.borrowing;

public interface BorrowingService {

    Borrowing borrowBook(Long bookId);//api/borrow/{bookId}   → emprunter un livre
    void returnBook(Long bookId);//api/borrow/return/{id}→ retourner un livre
    Borrowing getBorrowBooks(); //api/borrow/user/{id}  → liste des emprunts d'un utilisateur
}
