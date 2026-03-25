package com.bookstore.models;

public class Cart {
    public String type; //  "ADD" or "REMOVE"
    public Book book;   // The book being added or removed from the cart

    public Cart(String type, Book book) {
        this.type = type;
        this.book = book;
    }
}