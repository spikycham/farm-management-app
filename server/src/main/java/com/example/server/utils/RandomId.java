package com.example.server.utils;

import java.security.SecureRandom;

public class RandomId {
    private static final SecureRandom r = new SecureRandom();

    static public String get(int length) {
        String base = "0123456789abcdef";

        String res = "";
        for (int i = 0; i < length; i++) {
            int n = r.nextInt(16);
            res += base.charAt(n);
        }
        return res;
    }

    static public String get16() {
        return get(16);
    }
}
