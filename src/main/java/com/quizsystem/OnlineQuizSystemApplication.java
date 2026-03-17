package com.quizsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// This is the main entry point of our Spring Boot application
@SpringBootApplication
public class OnlineQuizSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineQuizSystemApplication.class, args);
        System.out.println("=================================");
        System.out.println("  Online Quiz System is running!");
        System.out.println("  URL: http://localhost:8080");
        System.out.println("=================================");
    }
}
