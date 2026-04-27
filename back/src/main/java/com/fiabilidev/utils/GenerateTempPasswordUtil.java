package com.fiabilidev.utils;

import lombok.experimental.UtilityClass;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@UtilityClass
public class GenerateTempPasswordUtil {

    /**
     * Generates a random password with a length of 12 characters.
     * The password must contain at least one uppercase letter, one lowercase letter, one digit
     * and one special character.
     */
    public String generateRandomPassword() {
        int length = 12;

        String upperCaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String specialCharacters = "!@#$%^&*()_+-=[]{}|;:,.<>?";

        StringBuilder password = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        password.append(upperCaseLetters.charAt(secureRandom.nextInt(upperCaseLetters.length())));
        password.append(lowerCaseLetters.charAt(secureRandom.nextInt(lowerCaseLetters.length())));
        password.append(digits.charAt(secureRandom.nextInt(digits.length())));
        password.append(specialCharacters.charAt(secureRandom.nextInt(specialCharacters.length())));

        String allCharacters = upperCaseLetters + lowerCaseLetters + digits + specialCharacters;
        for (int i = 4; i < length; i++) {
            password.append(allCharacters.charAt(secureRandom.nextInt(allCharacters.length())));
        }

        List<Character> passwordChars = new ArrayList<>();
        for (char c : password.toString().toCharArray()) {
            passwordChars.add(c);
        }
        Collections.shuffle(passwordChars, secureRandom);

        StringBuilder shuffledPassword = new StringBuilder();
        for (char c : passwordChars) {
            shuffledPassword.append(c);
        }
        return shuffledPassword.toString();
    }
}
