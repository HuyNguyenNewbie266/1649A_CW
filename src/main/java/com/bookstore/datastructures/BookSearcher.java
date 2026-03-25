package com.bookstore.datastructures;

import com.bookstore.models.Book;


public class BookSearcher {

    public MyLinkedList<Book> searchByTitle(MyLinkedList<Book> list, String keyword) {
        MyLinkedList<Book> results = new MyLinkedList<>();
        Node<Book> current = list.getHead();
        
        String lowerKeyword = keyword.toLowerCase();

        while (current != null) {
            Book book = current.data;
            if (book.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.addLast(book); 
            }
            current = current.next;
        }
        
        return results;
    }
}