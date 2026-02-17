package com.assign3.util;

import java.security.MessageDigest;

/**
 * HashUtil converts a raw password -> SHA-256 hash (HEX string).
 * Requirement: "Password must be hashed upon storing the values."
 */
public class HashUtil {

    /**
     * SHA-256 hashing method.
     * Output is HEX string like: a50364c27bf0...
     */
    public static String sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashedBytes = md.digest(input.getBytes("UTF-8"));

        // Convert bytes -> hex string
        StringBuilder sb = new StringBuilder();
        for (byte b : hashedBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    /**
     * If you want SHA-512 instead, use this method and store 128-char hex.
     */
    public static String sha512(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-512");
        byte[] hashedBytes = md.digest(input.getBytes("UTF-8"));

        StringBuilder sb = new StringBuilder();
        for (byte b : hashedBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
