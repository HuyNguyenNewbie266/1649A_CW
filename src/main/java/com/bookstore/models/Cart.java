package com.bookstore.models;

public class Cart {
    public String type; // Lưu "ADD" hoặc "REMOVE"
    public Book book;   // Cuốn sách bị tác động

    public Cart(String type, Book book) {
        this.type = type;
        this.book = book;
    }
}