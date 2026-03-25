package com.bookstore.datastructures;

import com.bookstore.models.Book;


public class BookSearcher {

    // Kỹ thuật: Chuyển đổi Linked List sang Array để đạt O(log n) khi tìm kiếm
    public Book binarySearchById(MyLinkedList<Book> list, Long targetId) {
        int n = list.size();
        if (n == 0) return null;

        Book[] arr = new Book[n];
        Node<Book> current = list.getHead();
        int index = 0;
        
        // Trích xuất dữ liệu ra mảng - Tốn O(n) thời gian và không gian
        while (current != null) {
            arr[index++] = current.data;
            current = current.next;
        }

        // Thực hiện Binary Search chuẩn trên Mảng - Tốn O(log n)
        int left = 0;
        int right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Long midId = arr[mid].getId();

            if (midId.equals(targetId)) {
                return arr[mid]; // Tìm thấy
            }
            if (midId < targetId) {
                left = mid + 1;  // Tìm nửa phải
            } else {
                right = mid - 1; // Tìm nửa trái
            }
        }
        return null; // Không tìm thấy
    }

    // Tìm kiếm tuyến tính (Linear Search) theo tên sách - Hỗ trợ tìm gần đúng (Contains)
    // Trả về một danh sách (MyLinkedList) vì có thể có nhiều sách trùng tên
    public MyLinkedList<Book> searchByTitle(MyLinkedList<Book> list, String keyword) {
        MyLinkedList<Book> results = new MyLinkedList<>();
        Node<Book> current = list.getHead();
        
        // Chuyển từ khóa về chữ thường để không phân biệt hoa/thường
        String lowerKeyword = keyword.toLowerCase();

        while (current != null) {
            Book book = current.data;
            // Kiểm tra xem tên sách có chứa từ khóa không
            if (book.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.addLast(book); // Thêm vào danh sách kết quả
            }
            current = current.next;
        }
        
        return results;
    }
}