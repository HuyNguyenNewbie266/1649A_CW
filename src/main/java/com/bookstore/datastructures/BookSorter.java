package com.bookstore.datastructures;

import com.bookstore.models.Book;

public class BookSorter {

    // Hàm gọi chính từ bên ngoài
    public Node<Book> mergeSort(Node<Book> head) {
        // Base case: Nếu list rỗng hoặc chỉ có 1 phần tử thì đã sắp xếp xong
        if (head == null || head.next == null) {
            return head;
        }

        // Bước 1: Chia đôi danh sách dùng kỹ thuật Rùa và Thỏ
        Node<Book> middle = getMiddle(head);
        Node<Book> nextOfMiddle = middle.next;
        middle.next = null; // Cắt đứt danh sách làm 2 nửa

        // Bước 2: Đệ quy sắp xếp từng nửa
        Node<Book> left = mergeSort(head);
        Node<Book> right = mergeSort(nextOfMiddle);

        // Bước 3: Trộn 2 nửa đã sắp xếp lại với nhau
        return sortedMerge(left, right);
    }

    public Node<Book> mergeSortDescending(Node<Book> head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node<Book> middle = getMiddle(head);
        Node<Book> nextOfMiddle = middle.next;
        middle.next = null;

        Node<Book> left = mergeSortDescending(head);
        Node<Book> right = mergeSortDescending(nextOfMiddle);

        return sortedMergeDescending(left, right);
    }

    
    public Node<Book> mergeSortByTitleFromAtoZ(Node<Book> head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node<Book> middle = getMiddle(head);
        Node<Book> nextOfMiddle = middle.next;
        middle.next = null;

        Node<Book> left = mergeSortByTitleFromAtoZ(head);
        Node<Book> right = mergeSortByTitleFromAtoZ(nextOfMiddle);

        return sortedMergeByTitleFromAtoZ(left, right);

    }


    public Node<Book> mergeSortByTitleFromZtoA(Node<Book> head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node<Book> middle = getMiddle(head);
        Node<Book> nextOfMiddle = middle.next;
        middle.next = null;

        Node<Book> left = mergeSortByTitleFromZtoA(head);
        Node<Book> right = mergeSortByTitleFromZtoA(nextOfMiddle);

        return sortedMergeByTitleFromZtoA(left, right);
    }

    private Node<Book> sortedMergeByTitleFromZtoA(Node<Book> left, Node<Book> right) {
    if (left == null) return right;
    if (right == null) return left;

    Node<Book> result;
    // So sánh tên của 2 cuốn sách
    if (left.data.getTitle().compareToIgnoreCase(right.data.getTitle()) >= 0) {
        result = left;
        result.next = sortedMergeByTitleFromZtoA(left.next, right);
    } else {
        result = right;
        result.next = sortedMergeByTitleFromZtoA(left, right.next);
    }
    return result;
}


    private Node<Book> sortedMergeByTitleFromAtoZ(Node<Book> left, Node<Book> right) {
        if (left == null) return right;
        if (right == null) return left;

        Node<Book> result;
        // So sánh tên của 2 cuốn sách
        if (left.data.getTitle().compareToIgnoreCase(right.data.getTitle()) <= 0) {
            result = left;
            result.next = sortedMergeByTitleFromAtoZ(left.next, right);
        } else {
            result = right;
            result.next = sortedMergeByTitleFromAtoZ(left, right.next);
        }
        return result;
    }




    // Kỹ thuật Fast & Slow Pointers để tìm Node chính giữa
    private Node<Book> getMiddle(Node<Book> head) {
        if (head == null) return head;
        Node<Book> slow = head;
        Node<Book> fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;          // Rùa đi 1 bước
            fast = fast.next.next;     // Thỏ đi 2 bước
        }
        return slow; // Khi thỏ đến đích, rùa đang ở chính giữa
    }

    // Hàm gộp 2 danh sách đã sắp xếp (Ở đây ví dụ sắp xếp theo Giá tăng dần)
    private Node<Book> sortedMerge(Node<Book> left, Node<Book> right) {
        if (left == null) return right;
        if (right == null) return left;

        Node<Book> result;
        // So sánh giá của 2 cuốn sách
        if (left.data.getPrice() <= right.data.getPrice()) {
            result = left;
            result.next = sortedMerge(left.next, right);
        } else {
            result = right;
            result.next = sortedMerge(left, right.next);
        }
        return result;
    }

    private Node<Book> sortedMergeDescending(Node<Book> left, Node<Book> right) {
        if (left == null) return right;
        if (right == null) return left;

        Node<Book> result;
        // So sánh giá của 2 cuốn sách
        if (left.data.getPrice() >= right.data.getPrice()) {
            result = left;
            result.next = sortedMergeDescending(left.next, right);
        } else {
            result = right;
            result.next = sortedMergeDescending(left, right.next);
        }
        return result;
    }
}