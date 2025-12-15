package com.example.PoetryManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PoetryManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(PoetryManagementApplication.class, args);
	}

}
