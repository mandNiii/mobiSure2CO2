package com.fiabilidev.utils;

import lombok.experimental.UtilityClass;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@UtilityClass
public class HashUtil {

    /**
     * Generates an employee ID based on the login and email as they are unique for each user.
     * @param login the login of the user
     * @param email the email of the user
     * @return the generated employee ID
     */
    public static Long generateEmployeeId(String login, String email) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String combined = login + email;
            byte[] hash = digest.digest(combined.getBytes(StandardCharsets.UTF_8));
            return bytesToLong(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not found", e);
        }
    }

    /**
     * Converts the first 8 bytes of the byte array to a long value.
     *
     * @param bytes the byte array to convert
     * @return the long value
     */
    private static Long bytesToLong(byte[] bytes) {
        return ((long) bytes[0] << 56)
                | ((long) bytes[1] & 0xFF) << 48
                | ((long) bytes[2] & 0xFF) << 40
                | ((long) bytes[3] & 0xFF) << 32
                | ((long) bytes[4] & 0xFF) << 24
                | ((long) bytes[5] & 0xFF) << 16
                | ((long) bytes[6] & 0xFF) << 8
                | ((long) bytes[7] & 0xFF);
    }
}
