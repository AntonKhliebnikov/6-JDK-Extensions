package io.serialization;

import io.serialization.model.User;

import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class SerializeUsers {
    private static final Path USERS_FILE = Path.of("uploaded", "users.ser");

    public static void run() {
        try {
            Files.createDirectories(USERS_FILE.getParent());

            List<User> users = new ArrayList<>();
            users.add(new User("Anton", "Khliebnikov", 39));
            users.add(new User("Kris", "Vovchanska", 29));
            users.add(new User("Polyna", "Barduk", 41));

            try (OutputStream outputStream = Files.newOutputStream(
                    USERS_FILE,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );
                 ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream)) {

                objectOutputStream.writeObject(users);
            }

            System.out.println("The user collection is saved to a file: " + USERS_FILE);

        } catch (Exception e) {
            System.out.println("Serialization error: " + e.getMessage());
        }
    }
}