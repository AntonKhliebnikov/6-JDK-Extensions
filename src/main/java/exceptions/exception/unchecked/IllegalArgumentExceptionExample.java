package exceptions.exception.unchecked;

public class IllegalArgumentExceptionExample {
    public static void main(String[] args) {
        try {
            int age = calculateAge(2030);
            System.out.println("Age: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        }
    }

    private static int calculateAge(int birthYear) {
        int currentYear = 2026;

        if (birthYear > currentYear) {
            throw new IllegalArgumentException("The year of birth cannot be in the future: " + birthYear);
        }

        return currentYear - birthYear;
    }
}