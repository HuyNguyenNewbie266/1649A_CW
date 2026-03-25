package com.bookstore.controllers;

import com.bookstore.datastructures.*;
import com.bookstore.models.Book;
import com.bookstore.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*") // Cho phép View (HTML/JS) gọi API mà không bị chặn lỗi CORS
public class BookController {

    @Autowired
    private BookRepository bookRepository;


    
    // Helper method: Lấy dữ liệu từ DB và đổ vào MyLinkedList tự viết
    private MyLinkedList<Book> loadBooksIntoMyLinkedList() {
        List<Book> dbBooks = bookRepository.findAll();
        MyLinkedList<Book> myList = new MyLinkedList<>();
        for (Book b : dbBooks) {
            myList.addLast(b);
        }
        return myList;
    }

    // Helper method: Chuyển MyLinkedList về List chuẩn để Spring Boot trả về JSON cho Web
    private List<Book> convertToList(Node<Book> head) {
        List<Book> result = new ArrayList<>();
        Node<Book> current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

// API 0: Lấy toàn bộ danh sách sách từ Database (Dữ liệu gốc chưa sắp xếp)
    @GetMapping
    public List<Book> getAllBooks() {
        // Chỉ đơn giản là gọi hàm findAll() có sẵn của Spring Data JPA
        return bookRepository.findAll();
    }

    // API 1: Hiển thị danh sách sách (Đã được sắp xếp bằng Merge Sort tự viết)
    @GetMapping("/lowest_sorted")
    public List<Book> getSortedBooks() {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
        BookSorter sorter = new BookSorter();
        // Gọi thuật toán Merge Sort O(n log n)
        Node<Book> sortedHead = sorter.mergeSort(myList.getHead()); 
        
        return convertToList(sortedHead);
    }

    @GetMapping("/highest_sorted")
    public List<Book> getSortedBooksDescending() {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
        BookSorter sorter = new BookSorter();
        // Gọi thuật toán Merge Sort O(n log n)
        Node<Book> sortedHead = sorter.mergeSortDescending(myList.getHead()); 
        
        return convertToList(sortedHead);
    }   

    // // API 2: Tìm kiếm sách theo ID bằng Binary Search
    // @GetMapping("/search/{id}")
    // public Book searchBookById(@PathVariable Long id) {
    //     MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
    //     BookSearcher searcher = new BookSearcher();
    //     // Gọi thuật toán Binary Search O(log n)
    //     Book foundBook = searcher.binarySearchById(myList, id);
        
    //     if (foundBook == null) {
    //         throw new RuntimeException("Không tìm thấy sách với ID: " + id);
    //     }
    //     return foundBook;
    // }

    // API 3: Tìm kiếm theo tên (Linear Search)
    @GetMapping("/search-name")
    public List<Book> searchBookByTitle(@RequestParam String title) {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        BookSearcher searcher = new BookSearcher();
        
        // Gọi hàm tìm kiếm O(n)
        MyLinkedList<Book> foundBooks = searcher.searchByTitle(myList, title);
        
        if (foundBooks.isEmpty()) {
            throw new RuntimeException("Không tìm thấy sách nào chứa từ khóa: " + title);
        }
        return convertToList(foundBooks.getHead());
    }

    @GetMapping("/sorted-title-atoz")
    public List<Book> getSortedBooksByTitleFromAtoZ() {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
        BookSorter sorter = new BookSorter();
        Node<Book> sortedHead = sorter.mergeSortByTitleFromAtoZ(myList.getHead()); 
        
        return convertToList(sortedHead);
    }

    @GetMapping("/sorted-title-ztoA")
    public List<Book> getSortedBooksByTitleFromZtoA() {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
        BookSorter sorter = new BookSorter();
        Node<Book> sortedHead = sorter.mergeSortByTitleFromZtoA(myList.getHead()); 
        
        return convertToList(sortedHead);
    }

}