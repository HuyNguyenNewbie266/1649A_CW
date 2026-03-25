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

    private static MyLinkedList<Book> currentCart = new MyLinkedList<>();
    private static MyStack<Cart> undoStack = new MyStack<>();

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

    @PostMapping("/add")
    public String addToCart(@RequestBody Book book) {
        currentCart.addLast(book);
        undoStack.push(new Cart("ADD", book)); // Đẩy vào Stack
        return "Added to cart!";
        
    }

    @PostMapping("/remove")
    public String removeFromCart(@RequestBody Book book) {
        currentCart.remove(book);
        undoStack.push(new Cart("REMOVE", book));
        return "Removed from cart!";
    }

   
    @PostMapping("/undo")
    public String undoAction() {
        if (undoStack.isEmpty()) {
            return "No actions to undo!";
        }
        
       
        Cart lastAction = undoStack.pop();
        
        if (lastAction.type.equals("ADD")) {
            currentCart.remove(lastAction.book); 
            return "Undo: Removed '" + lastAction.book.getTitle() + "' from cart.";
        } else {
            currentCart.addLast(lastAction.book); // Lúc trước Remove, giờ Undo thì Add lại
            return "Undo: Added '" + lastAction.book.getTitle() + "' to cart.";
        }
    }

    @PostMapping("/checkout")
    public String checkout() {
        if (currentCart.isEmpty()) {
            return "Empty cart!";
        }
        Order newOrder = new Order("ORD-" + System.currentTimeMillis(),
         "Nguyen Tan Huy",
         "To The Moon");
        
        Node<Book> current = currentCart.getHead();
        while (current != null) {
            newOrder.addBook(current.data);
            current = current.next;
        }

        OrderController.addOrderToQueue(newOrder);

        currentCart = new MyLinkedList<>(); 
        undoStack = new MyStack<>();        
        
        return "Order placed successfully! Your order with " + newOrder.getBooks().size() + " books has been added to the processing queue.";

    }
}