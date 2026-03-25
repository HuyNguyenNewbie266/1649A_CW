package com.bookstore.models;
import com.bookstore.datastructures.MyLinkedList;

public class Order {
    private String orderId;
    private String customerName;
    private String shippingAddress;
    private MyLinkedList<Book> books;

    public Order(String orderId, String customerName, String shippingAddress) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.books = new MyLinkedList<>(); 
    }

    // Getters and Setters...
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getShippingAddress() { return shippingAddress; }
    public MyLinkedList<Book> getBooks() { return books; }
    
    public void addBook(Book book) {
        this.books.addLast(book);
    }
}