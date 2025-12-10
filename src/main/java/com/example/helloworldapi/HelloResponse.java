package com.example.helloworldapi;

/** Response object containing the greeting message. */
public class HelloResponse {

  private String message;

  /** Default constructor. */
  public HelloResponse() {
  }

  /**
   * Constructor with message.
   *
   * @param message the greeting message
   */
  public HelloResponse(String message) {
    this.message = message;
  }

  /**
   * Gets the greeting message.
   *
   * @return the greeting message
   */
  public String getMessage() {
    return message;
  }

  /**
   * Sets the greeting message.
   *
   * @param message the greeting message to set
   */
  public void setMessage(String message) {
    this.message = message;
  }
}
