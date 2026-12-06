package com.team.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApp {
    public static void main(String[] args) {
        SpringApplication.run(LibraryApp.class, args);
        System.out.println("Cozy Corner Library UI: http://localhost:8080/");
        System.out.println("Cozy Corner REST API:   http://localhost:8080/api/books");
        System.out.println("Application Info API:   http://localhost:8080/api/info");
    }
}
