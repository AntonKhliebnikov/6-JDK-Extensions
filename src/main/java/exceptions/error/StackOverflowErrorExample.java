package exceptions.error;

public class StackOverflowErrorExample {
    public static void main(String[] args) {
        try {
            System.out.println("For example: caused infinite recursion");
            throw new StackOverflowError("StackOverflowError for demonstration");
        } catch (StackOverflowError error) {
            System.out.println("Caught StackOverflowError: " + error.getMessage());
        }
    }
}