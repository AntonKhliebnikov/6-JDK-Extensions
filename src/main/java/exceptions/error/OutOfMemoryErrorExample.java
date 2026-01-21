package exceptions.error;

public class OutOfMemoryErrorExample {
    public static void main(String[] args) {
        try {
            System.out.println("For example: сreate a lot of objects in an infinite loop...");
            throw new OutOfMemoryError("OutOfMemoryError for demonstration");
        } catch (OutOfMemoryError error) {
            System.out.println("Caught OutOfMemoryError: " + error.getMessage());
        }
    }
}