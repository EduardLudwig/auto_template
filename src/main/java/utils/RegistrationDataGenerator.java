package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistrationDataGenerator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("MMddHHmmss");

    private static String getFormattedDateTime() {
        return LocalDateTime.now().format(FORMATTER);
    }

    public static String generateEmail() {
        return "email+" + getFormattedDateTime() + "@gmail.com";
    }

    public static String generateFirstName() {
        return "testUser" + getFormattedDateTime();
    }

    public static String generateLastName() {
        return "userTest" + getFormattedDateTime();
    }
}

