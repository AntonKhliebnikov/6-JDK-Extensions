package io.serialization;

import io.serialization.model.User;

import java.io.InputStream;
import java.io.ObjectInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DeserializeUsers {
    private static final Path USERS_FILE = Path.of("uploaded", "users.ser");

    public static void run() {
        if (!Files.exists(USERS_FILE)) {
            System.out.println("File not found: " + USERS_FILE);
            return;
        }

        try (InputStream inputStream = Files.newInputStream(USERS_FILE);
             ObjectInputStream objectInputStream = new ObjectInputStream(inputStream)) {

            @SuppressWarnings("unchecked")
            List<User> users = (List<User>) objectInputStream.readObject();

            System.out.println("Users from file:");
            for (User user : users) {
                System.out.println(" - " + user);
            }

        } catch (Exception e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
    }
}