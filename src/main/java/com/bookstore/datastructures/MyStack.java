package com.bookstore.datastructures;

public class MyStack<T> {
    private MyLinkedList<T> list;

    public MyStack() {
        this.list = new MyLinkedList<>();
    }

    // Thêm thao tác mới vào đỉnh Stack - O(1)
    public void push(T item) {
        list.addFirst(item);
    }

    // Lấy thao tác gần nhất ra để hoàn tác (Undo) - O(1)
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty! Không có lịch sử để hoàn tác.");
        }
        return list.removeFirst();
    }

    // Xem trước phần tử trên đỉnh mà không xóa - O(1)
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}