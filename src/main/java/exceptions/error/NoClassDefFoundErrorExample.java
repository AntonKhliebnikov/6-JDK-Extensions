package exceptions.error;

public class NoClassDefFoundErrorExample {
    public static void main(String[] args) {
        try {
            System.out.println("For example: the class was present at compilation, but is missing at runtime.");
            throw new NoClassDefFoundError("NoClassDefFoundError: class missing at runtime");
        } catch (NoClassDefFoundError error) {
            System.out.println("Caught NoClassDefFoundError: " + error.getMessage());
        }
    }
}