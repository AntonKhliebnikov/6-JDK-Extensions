package regex.password;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class PasswordValidator {
    private static final Pattern PASSWORD_REGEX_PATTERN = Pattern.compile("^(?=.*\\d)(?=.*[,./?])(?=.*[A-Z]).{8,}$");
    
    public static void run() {
        try(Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter a password");
            System.out.println("Rules: " +
                    "minimum 8 characters, " +
                    "minimum 1 number, " +
                    "minimum 1 special character from [, . / ?], " +
                    "minimum 1 uppercase letter: ");
            String userInput = scanner.nextLine().trim();

            Matcher matcher = PASSWORD_REGEX_PATTERN.matcher(userInput);
            boolean isPasswordValid = matcher.matches();

            if (isPasswordValid) {
                System.out.println("The password is correct");
            } else {
                System.out.println("The password is incorrect");
            }
        } catch (PatternSyntaxException e) {
            System.out.println("RegEx error: " + e.getMessage());
        }
    }
}