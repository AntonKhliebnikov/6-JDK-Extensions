package exceptions.exception.checked;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ParseExceptionExample {
    public static void main(String[] args) {
        try {
            parseDate("2026-01-01");
        } catch (ParseException e) {
            System.out.println("Caught ParseException: " + e.getMessage());
        }
    }

    private static void parseDate(String date) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        format.setLenient(false);

        format.parse(date);

        System.out.println("The date is correct: " + date);
    }
}