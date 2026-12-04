package com.example.server.utils;

import java.security.SecureRandom;

public class RandomId {
    static public String get(int length) {
        SecureRandom r = new SecureRandom();
        Long n = r.nextLong();
        return Long.toHexString(n);
    }
}
