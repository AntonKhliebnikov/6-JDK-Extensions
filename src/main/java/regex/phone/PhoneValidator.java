package regex.phone;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class PhoneValidator {
    private static final Pattern PHONE_REGEX_PATTERN = Pattern.compile("^380(\\d{2})(\\d{7})$");

    public static void run() {
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter a phone number");
            System.out.println("Rules: " +
                    "the first three characters are 380," +
                    " then 2 digits are the operator code," +
                    " 12 digits in total: ");
            String userInput = scanner.nextLine().trim();

            Matcher matcher = PHONE_REGEX_PATTERN.matcher(userInput);
            boolean isPhoneValid = matcher.matches();

            if (isPhoneValid) {
                System.out.println("Phone is correct");
            } else {
                System.out.println("Phone is incorrect");
            }
        } catch (PatternSyntaxException e) {
            System.out.println("RegEx error: " + e.getMessage());
        }
    }
}