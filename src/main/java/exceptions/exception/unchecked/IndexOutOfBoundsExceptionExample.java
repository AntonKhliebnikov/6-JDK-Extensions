package exceptions.exception.unchecked;

import java.util.List;

public class IndexOutOfBoundsExceptionExample {
    public static void main(String[] args) {
        List<String> users = List.of("Anton", "Andriy");

        try {
            System.out.println(getUserByIndex(users, 5));
        } catch (IndexOutOfBoundsException exception) {
            System.out.println("Caught IndexOutOfBoundsException: " + exception.getMessage());
        }
    }

    private static String getUserByIndex(List<String> users, int index) {
        if (index < 0 || index >= users.size()) {
            throw new IndexOutOfBoundsException("Index " + index + " out of range 0.." + (users.size() - 1));
        }
        return users.get(index);
    }
}