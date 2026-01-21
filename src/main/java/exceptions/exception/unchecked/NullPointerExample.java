package exceptions.exception.unchecked;

public class NullPointerExample {
    public static void main(String[] args) {
        String text = null;

        try {
            String upperCaseText = text.toUpperCase();
            System.out.println("Result: " + upperCaseText);

        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
    }
}