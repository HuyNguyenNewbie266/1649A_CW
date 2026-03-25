package com.bookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone; // Bổ sung thư viện này

@SpringBootApplication
public class BookstoreApiApplication {

  public static void main(String[] args) {
    // Ép JVM sử dụng múi giờ chuẩn, chặn Windows gửi "Asia/Saigon" xuống DB
    TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh")); 
    
    SpringApplication.run(BookstoreApiApplication.class, args);
  }

}