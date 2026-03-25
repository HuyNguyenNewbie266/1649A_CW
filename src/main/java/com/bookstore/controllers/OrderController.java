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

    // Hàng đợi đơn hàng dùng chung
    private static MyQueue<Order> orderQueue = new MyQueue<>();

    // CÂY CẦU KẾT NỐI: Hàm public static để CartController đẩy đơn hàng sang
    public static void addOrderToQueue(Order order) {
        orderQueue.enqueue(order);
    }

    // @Autowired
    // private BookRepository bookRepository;

    // API: Nhân viên kho bấm "Xử lý đơn" -> Lấy ra khỏi Hàng đợi (Dequeue)
    @PostMapping("/process")
    public String processOrder() {
        if (orderQueue.isEmpty()) {
            // english
            return "The order queue is empty, no orders to process!";
        }

        // Lấy đơn hàng ĐẦU TIÊN ra khỏi Queue (O(1))
        Order orderToProcess = orderQueue.dequeue();
        
        // Lấy thông tin để hiển thị
        int totalBooks = orderToProcess.getBooks().size();
        String firstBookTitle = orderToProcess.getBooks().getHead().data.getTitle();

        return "📦 Đã xử lý xong đơn " + orderToProcess.getOrderId() + " (Gồm " + totalBooks + " cuốn. Cuốn đầu: " + firstBookTitle + "). Còn lại: " + orderQueue.size() + " đơn trong Queue.";
    }

    @GetMapping
    public List<Order> getOrdersInQueue() {
        return orderQueue.toList();
    }
}