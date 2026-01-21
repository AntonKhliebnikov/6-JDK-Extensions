package io.names;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class NamesFileConsoleFlow {
    private final NamesFilePathProvider namesFilePathProvider;
    private final NamesFileService namesFileService;

    public NamesFileConsoleFlow() {
        this.namesFilePathProvider = new NamesFilePathProvider();
        this.namesFileService = new NamesFileService();
    }

    public void run(Scanner scanner) {
        while (true) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> handleCreateNamesFile(scanner);
                case "2" -> handleReadNamesFile();
                case "3" -> {
                    System.out.println("The program is completed! Have a nice day!");
                    return;
                }
                default -> System.out.println("Unknown command.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("Options:");
        System.out.println();
        System.out.println("1) Enter a list of names");
        System.out.println("2) View list of names");
        System.out.println("3) Exit");
        System.out.println();
        System.out.print("Make a choice: ");
    }

    private void handleCreateNamesFile(Scanner scanner) {
        try {
            namesFilePathProvider.ensureNamesFileDirectoryExists();
            Path namesFilePath = namesFilePathProvider.getNamesFilePath();

            System.out.print("Please enter a list of names separated by one space: ");
            String userListOfNames = readMultilineText(scanner);

            namesFileService.writeNamesToFile(namesFilePath, userListOfNames);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void handleReadNamesFile() {
        try {
            Path namesFilePath = namesFilePathProvider.getNamesFilePath();

            if (!Files.exists(namesFilePath)) {
                System.out.println("File not found: " + namesFilePath);
                return;
            }

            namesFileService.printNamesList(namesFilePath);
        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }
    }

    private String readMultilineText(Scanner scanner) {
        StringBuilder textBuilder = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                break;
            }
            textBuilder.append(line).append(System.lineSeparator());
        }
        return textBuilder.toString();
    }
}