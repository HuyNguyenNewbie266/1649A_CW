package com.bookstore.controllers;

import java.util.List;

import com.bookstore.datastructures.MyQueue;
// import com.bookstore.models.Book;
import com.bookstore.models.Order;
// import com.bookstore.repositories.BookRepository;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private static MyQueue<Order> orderQueue = new MyQueue<>();

    public static void addOrderToQueue(Order order) {
        orderQueue.enqueue(order);
    }



    @PostMapping("/process")
    public String processOrder() {
        if (orderQueue.isEmpty()) {
            return "The order queue is empty, no orders to process!";
        }

        Order orderToProcess = orderQueue.dequeue();
        
        int totalBooks = orderToProcess.getBooks().size();
        String firstBookTitle = orderToProcess.getBooks().getHead().data.getTitle();

        return "Processed order " + orderToProcess.getOrderId() + " (Contains " + totalBooks + " books. First book: " + firstBookTitle + "). Remaining orders in Queue: " + orderQueue.size() + ".";
    }

    @GetMapping
    public List<Order> getOrdersInQueue() {
        return orderQueue.toList();
    }
}