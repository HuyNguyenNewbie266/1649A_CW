package com.bookstore.datastructures;

import java.util.List;

import java.util.ArrayList;

// Xây dựng Queue dựa trên MyLinkedList (Composition)
public class MyQueue<T> {
    private MyLinkedList<T> list;

    public MyQueue() {
        this.list = new MyLinkedList<>();
    }

    // Thêm đơn hàng vào cuối hàng đợi - O(1)
    public void enqueue(T item) {
        list.addLast(item);
    }

    // Lấy đơn hàng ở đầu ra để xử lý - O(1)
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty! Không có đơn hàng nào để xử lý.");
        }
        return list.removeFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    public int size() {
        return list.size();
    }
    

    // Thêm hàm này vào bên trong class MyQueue
public List<T> toList() {
    List<T> result = new ArrayList<>();
    // Giả sử MyQueue của bạn đang bọc class MyLinkedList tên là 'list'
    Node<T> current = list.getHead(); 
    while (current != null) {
        result.add(current.data);
        current = current.next;
    }
    return result;
}
}