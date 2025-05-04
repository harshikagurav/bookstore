package com.YP.bookstore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication // This annotation denotes a Spring Boot application.
public class BookstoreApplication {

	public static void main(String[] args) {
		// SpringApplication.run() method starts the entire Spring framework.
		SpringApplication.run(BookstoreApplication.class, args);
	}

}
