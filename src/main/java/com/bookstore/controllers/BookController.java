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
@CrossOrigin(origins = "*") 
public class BookController {

    @Autowired
    private BookRepository bookRepository;


    
    private MyLinkedList<Book> loadBooksIntoMyLinkedList() {
        List<Book> dbBooks = bookRepository.findAll();
        MyLinkedList<Book> myList = new MyLinkedList<>();
        for (Book b : dbBooks) {
            myList.addLast(b);
        }
        return myList;
    }

    private List<Book> convertToList(Node<Book> head) {
        List<Book> result = new ArrayList<>();
        Node<Book> current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @GetMapping("/lowest_sorted")
    public List<Book> getSortedBooks() {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
        BookSorter sorter = new BookSorter();
        Node<Book> sortedHead = sorter.mergeSort(myList.getHead()); 
        
        return convertToList(sortedHead);
    }

    @GetMapping("/highest_sorted")
    public List<Book> getSortedBooksDescending() {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        
        BookSorter sorter = new BookSorter();
        Node<Book> sortedHead = sorter.mergeSortDescending(myList.getHead()); 
        
        return convertToList(sortedHead);
    }   


    @GetMapping("/search-name")
    public List<Book> searchBookByTitle(@RequestParam String title) {
        MyLinkedList<Book> myList = loadBooksIntoMyLinkedList();
        BookSearcher searcher = new BookSearcher();
        
        MyLinkedList<Book> foundBooks = searcher.searchByTitle(myList, title);
        
        if (foundBooks.isEmpty()) {
            throw new RuntimeException("No books found containing keyword: " + title);
          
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