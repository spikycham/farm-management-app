package com.example.server.utils;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class RandomIdTest {
  @Test
  void get16LengthId() {
    var id = RandomId.get16();

    assertTrue(id.length() == 16);
    for (int i = 0; i < id.length(); i++) {
      var ch = id.charAt(i);
      int val = Character.digit(ch, 16);
      assertTrue(val >= 0 && val < 16);
    }
  }
}
