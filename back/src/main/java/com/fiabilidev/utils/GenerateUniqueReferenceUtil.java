package com.fiabilidev.utils;

import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@UtilityClass
public class GenerateUniqueReferenceUtil {

    /**
     * Generates a unique reference number.
     * @param prefix the prefix to be added to the reference number
     * @return the generated reference number
     */
    public static String generateUniqueReferenceNumber(String prefix) {
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String uuidPart = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        return prefix+ datePart + "-" + uuidPart;
    }
}
