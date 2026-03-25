package com.bookstore.datastructures;

import java.util.List;

import java.util.ArrayList;

public class MyQueue<T> {
    private MyLinkedList<T> list;

    public MyQueue() {
        this.list = new MyLinkedList<>();
    }

    public void enqueue(T item) {
        list.addLast(item);
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty!");
        }
        return list.removeFirst();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    public int size() {
        return list.size();
    }
    

public List<T> toList() {
    List<T> result = new ArrayList<>();
    Node<T> current = list.getHead(); 
    while (current != null) {
        result.add(current.data);
        current = current.next;
    }
    return result;
}
}