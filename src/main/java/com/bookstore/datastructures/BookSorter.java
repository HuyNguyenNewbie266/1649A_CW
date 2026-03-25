package com.bookstore.datastructures;

import com.bookstore.models.Book;

public class BookSorter {

    public Node<Book> mergeSort(Node<Book> head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node<Book> middle = getMiddle(head);
        Node<Book> nextOfMiddle = middle.next;
        middle.next = null; 

        Node<Book> left = mergeSort(head);
        Node<Book> right = mergeSort(nextOfMiddle);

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
        if (left.data.getTitle().compareToIgnoreCase(right.data.getTitle()) <= 0) {
            result = left;
            result.next = sortedMergeByTitleFromAtoZ(left.next, right);
        } else {
            result = right;
            result.next = sortedMergeByTitleFromAtoZ(left, right.next);
        }
        return result;
    }


    private Node<Book> getMiddle(Node<Book> head) {
        if (head == null) return head;
        Node<Book> slow = head;
        Node<Book> fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;         
            fast = fast.next.next;    
        }
        return slow; 
    }



    private Node<Book> sortedMerge(Node<Book> left, Node<Book> right) {
        if (left == null) return right;
        if (right == null) return left;

        Node<Book> result;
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