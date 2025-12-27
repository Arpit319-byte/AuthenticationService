package com.example.AuthenticationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthenticationServiceApplication {

	private static final Logger logger = LoggerFactory.getLogger(AuthenticationServiceApplication.class);

	public static void main(String[] args) {
		logger.info("========================================");
		logger.info("Starting AuthenticationService Application...");
		logger.info("========================================");
		SpringApplication.run(AuthenticationServiceApplication.class, args);
		logger.info("========================================");
		logger.info("AuthenticationService Application Started Successfully!");
		logger.info("Server running on: http://localhost:8080");
		logger.info("========================================");
	}

}
