package com.example.helloworldapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Main Spring Boot application class for the Hello World API. */
@SpringBootApplication
public class HelloWorldApiApplication {

  /**
   * Main entry point for the Spring Boot application.
   *
   * @param args command line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(HelloWorldApiApplication.class, args);
  }
}
