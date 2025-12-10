package com.example.helloworldapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** REST controller for handling hello world endpoints. */
@RestController
public class HelloController {

  /**
   * Handles GET requests to the root path and returns a greeting message.
   *
   * @param name the name to greet (defaults to "World")
   * @return HelloResponse containing the greeting message
   */
  @GetMapping("/")
  public HelloResponse hello(
      @RequestParam(defaultValue = "World", required = false) String name) {
    String trimmedName = name.trim();
    String message = "Hello " + trimmedName + "!";
    return new HelloResponse(message);
  }
}
