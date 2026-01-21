package exceptions.exception.checked;

import java.io.IOException;

public class IoExceptionExample {
    public static void main(String[] args) {
        try {
            readFile("users.txt");
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
    }

    private static void readFile(String fileName) throws IOException {
        boolean fileExists = false;

        if (!fileExists) {
            throw new IOException("File '" + fileName + "' not found.");
        }
    }
}