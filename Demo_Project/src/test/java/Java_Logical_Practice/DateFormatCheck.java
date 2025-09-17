package Java_Logical_Practice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateFormatCheck {
    public static void main(String[] args) {
        String inputDate = "06-08-2025"; // Try changing this to test

        if (isValidDateFormat(inputDate)) {
            System.out.println("Valid format: dd-MM-yyyy");
        } else {
            System.out.println("Invalid date format");
        }
    }

    public static boolean isValidDateFormat(String dateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        try {
            LocalDate.parse(dateStr, formatter); // parse will fail if format is wrong
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
