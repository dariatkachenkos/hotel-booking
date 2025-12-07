package com.hotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HotelApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(HotelApplication.class, args);
        System.out.println("===========================================");
        System.out.println("Hotel Booking System запущено!");
        System.out.println("  API: http://localhost:8080");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
    }
}
