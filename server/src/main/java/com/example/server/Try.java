package com.example.server;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Try {
  @GetMapping("/greet")
  public String greet() {
    return "Hello, world!";
  }
}
