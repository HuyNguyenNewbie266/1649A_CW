package com.bookstore.datastructures;

public class MyLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Thêm vào đầu danh sách (Dùng cho Stack Push)
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head; // Trỏ node mới vào head cũ
            head = newNode;      // Cập nhật head mới
        }
        size++;
    }

    // Thêm vào cuối danh sách (Dùng cho Queue Enqueue)
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Xóa và lấy phần tử ở đầu danh sách (Dùng cho Queue Dequeue và Stack Pop)
    public T removeFirst() {
        if (head == null) {
            return null; // Hoặc ném Exception
        }
        T data = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return data;
    }

    // Lấy phần tử ở đầu nhưng không xóa (Dùng cho Stack Peek)
    public T getFirst() {
        if (head == null) return null;
        return head.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
    // Lấy Node đầu tiên (Dùng cho các thuật toán duyệt danh sách, Sắp xếp, v.v.)
    public Node<T> getHead() {
        return this.head;
    }

    // Thêm hàm xóa 1 phần tử bất kỳ (Dùng cho nút Xóa khỏi giỏ hàng) - O(n)
    public boolean remove(T item) {
        if (head == null) return false;
        
        // Trường hợp phần tử cần xóa nằm ngay đầu (head)
        if (head.data.equals(item)) {
            removeFirst();
            return true;
        }
        
        // Tìm và xóa ở giữa hoặc cuối
        Node<T> current = head;
        while (current.next != null) {
            // Dùng equals() để so sánh object
            if (current.next.data.equals(item)) {
                current.next = current.next.next; // Trỏ vượt qua node cần xóa (Ngắt kết nối)
                if (current.next == null) {
                    tail = current; // Cập nhật lại tail nếu vừa xóa node cuối cùng
                }
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }
}