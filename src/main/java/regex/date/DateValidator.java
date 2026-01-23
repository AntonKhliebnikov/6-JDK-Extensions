package regex.date;

import java.time.*;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class DateValidator {
    private static final Pattern FULL_DATE_PATTERN = Pattern.compile(
            "^(?<day>\\d{1,2})(?<separator>[./])(?<month>\\d{1,2})\\k<separator>(?<year>\\d{4})" +
                    "(?:\\s+(?<hour>\\d{1,2}):(?<minute>\\d{2})(?::(?<second>\\d{2}))?)?$"
    );

    private static final Pattern MONTH_YEAR_PATTERN = Pattern.compile(
            "^(?<month>\\d{1,2})\\.(?<year>\\d{4})$"
    );

    private static final Pattern YEAR_ONLY_PATTERN = Pattern.compile(
            "^(?<year>\\d{4})$"
    );

    public static void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter date: ");
            String userInput = scanner.nextLine().trim();
            try {
                if (validateAndPrintFullDate(userInput)) {
                    return;
                }
                if (validateAndPrintMonthYear(userInput)) {
                    return;
                }
                if (validateAndPrintYearOnly(userInput)) {
                    return;
                }

                System.out.println("The date is incorrect");

            } catch (PatternSyntaxException e) {
                System.out.println("RegEx error: " + e.getMessage());
            }
        }
    }

    private static boolean validateAndPrintFullDate(String userInput) {
        Matcher matcher = FULL_DATE_PATTERN.matcher(userInput);
        if (!matcher.matches()) {
            return false;
        }

        try {
            int day = Integer.parseInt(matcher.group("day"));
            int month = Integer.parseInt(matcher.group("month"));
            int year = Integer.parseInt(matcher.group("year"));

            String hourText = matcher.group("hour");
            String minuteText = matcher.group("minute");
            String secondText = matcher.group("second");

            LocalDate date = LocalDate.of(year, month, day);
            System.out.println("The date is correct");
            System.out.println(day + " – day of the month");
            System.out.println(month + " – month of the year");
            System.out.println(year + " – year");

            if (hourText != null && minuteText != null) {
                int hour = Integer.parseInt(hourText);
                int minute = Integer.parseInt(minuteText);
                int second = (secondText == null) ? 0 : Integer.parseInt(secondText);

                LocalTime time = LocalTime.of(hour, minute, second);
                System.out.println(hour + " – hours");
                System.out.println(minute + " – minutes");
                if (secondText != null) {
                    System.out.println(second + " – seconds");
                }

            }

            return true;

        } catch (DateTimeException e) {
            System.out.println("The date is incorrect");
            return true;
        }
    }

    private static boolean validateAndPrintMonthYear(String userInput) {
        Matcher matcher = MONTH_YEAR_PATTERN.matcher(userInput);
        if (!matcher.matches()) {
            return false;
        }

        int month = Integer.parseInt(matcher.group("month"));
        int year = Integer.parseInt(matcher.group("year"));

        try {
            YearMonth yearMonth = YearMonth.of(year, month);

            System.out.println("The date is correct");
            System.out.println(month + " – month of the year");
            System.out.println(year + " – year");

            return true;

        } catch (DateTimeException exception) {
            System.out.println("The date is incorrect");
            return true;
        }
    }

    private static boolean validateAndPrintYearOnly(String userInput) {
        Matcher matcher = YEAR_ONLY_PATTERN.matcher(userInput);
        if (!matcher.matches()) {
            return false;
        }

        int year = Integer.parseInt(matcher.group("year"));

        try {
            Year checkedYear = Year.of(year);

            System.out.println("The date is correct");
            System.out.println(checkedYear.getValue() + " – year");

            return true;

        } catch (DateTimeException e) {
            System.out.println("The date is incorrect");
            return true;
        }
    }
}