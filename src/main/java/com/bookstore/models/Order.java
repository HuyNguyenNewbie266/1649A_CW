package com.bookstore.models;
import com.bookstore.datastructures.MyLinkedList;

// Class này tạm thời không cần @Entity vì ta sẽ xử lý nó trên RAM (bằng Queue tự viết)
public class Order {
    private String orderId;
    private String customerName;
    private String shippingAddress;
    private MyLinkedList<Book> books; // Sử dụng MyLinkedList bạn vừa tạo thay vì java.util.List!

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