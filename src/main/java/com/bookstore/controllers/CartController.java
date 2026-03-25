package com.bookstore.controllers;

import com.bookstore.datastructures.*;
import com.bookstore.models.Book;
import com.bookstore.models.Cart;
import com.bookstore.models.Order;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    // Giỏ hàng hiện tại (Linked List)
    private static MyLinkedList<Book> currentCart = new MyLinkedList<>();
    // Lịch sử thao tác để Undo (Stack)
    private static MyStack<Cart> undoStack = new MyStack<>();

    // Lấy giỏ hàng hiện tại ra web
    @GetMapping
    public List<Book> getCart() {
        List<Book> list = new ArrayList<>();
        Node<Book> current = currentCart.getHead();
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }

    // Nút: Thêm vào giỏ
    @PostMapping("/add")
    public String addToCart(@RequestBody Book book) {
        currentCart.addLast(book);
        undoStack.push(new Cart("ADD", book)); // Đẩy vào Stack
        return "Đã thêm vào giỏ hàng!";
    }

    // Nút X: Xóa khỏi giỏ
    @PostMapping("/remove")
    public String removeFromCart(@RequestBody Book book) {
        currentCart.remove(book);
        undoStack.push(new Cart("REMOVE", book)); // Đẩy vào Stack
        return "Đã xóa khỏi giỏ!";
    }

    // NÚT UNDO THẦN THÁNH
    @PostMapping("/undo")
    public String undoAction() {
        if (undoStack.isEmpty()) {
            return "Không có thao tác nào để Hoàn tác!";
        }
        
        // Pop thao tác gần nhất ra
        Cart lastAction = undoStack.pop();
        
        // Làm ngược lại thao tác đó
        if (lastAction.type.equals("ADD")) {
            currentCart.remove(lastAction.book); // Lúc trước Add, giờ Undo thì Remove
            return "Hoàn tác: Đã rút cuốn '" + lastAction.book.getTitle() + "' khỏi giỏ.";
        } else {
            currentCart.addLast(lastAction.book); // Lúc trước Remove, giờ Undo thì Add lại
            return "Hoàn tác: Đã khôi phục cuốn '" + lastAction.book.getTitle() + "' vào giỏ.";
        }
    }

   // NÚT MUA HÀNG (Checkout) -> Đẩy cả giỏ hàng vào OrderQueue
    @PostMapping("/checkout")
    public String checkout() {
        if (currentCart.isEmpty()) {
            return "Empty cart!";
        }
        Order newOrder = new Order("ORD-" + System.currentTimeMillis(), "Nguyen Tan Huy", "Hà Nội");
        
        // Chép toàn bộ sách từ Giỏ hàng (Linked List) sang Đơn hàng
        Node<Book> current = currentCart.getHead();
        while (current != null) {
            newOrder.addBook(current.data);
            current = current.next;
        }

        // CHỐT HẠ: Đẩy đơn hàng vừa tạo thẳng vào Queue của OrderController
        OrderController.addOrderToQueue(newOrder);

        // Làm sạch giỏ hàng và lịch sử Undo để đón khách mới
        currentCart = new MyLinkedList<>(); 
        undoStack = new MyStack<>();        
        
        // English: Return a message confirming the order and showing how many books were in it, and how many orders are now in the Queue.
        return "Order placed successfully! Your order with " + newOrder.getBooks().size() + " books has been added to the processing queue.";

    }
}