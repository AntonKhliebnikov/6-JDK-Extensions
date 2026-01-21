package io.text;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class TextFileConsoleFlow {
    private final DocsDirectoryInitializer docsDirectoryInitializer;
    private final TextFileCreationService textFileCreationService;
    private final TextFileSearchService textFileSearchService;
    private final SearchWordPatternFactory searchWordPatternFactory;

    public TextFileConsoleFlow() {
        this.docsDirectoryInitializer = new DocsDirectoryInitializer();
        this.textFileCreationService = new TextFileCreationService();
        this.textFileSearchService = new TextFileSearchService();
        this.searchWordPatternFactory = new SearchWordPatternFactory();
    }

    public void run(Scanner scanner) {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleCreateFile(scanner);
                case "2" -> handleSearch(scanner);
                case "3" -> {
                    System.out.println("Have a nice day!");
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
        System.out.println("1) Create new text file");
        System.out.println("2) Search files by word");
        System.out.println("3) Exit");
        System.out.println();
        System.out.print("Make a choice: ");
    }

    private void handleCreateFile(Scanner scanner) {
        try {
            docsDirectoryInitializer.ensureDocsDirectoryExists();
            Path docsDirectory = docsDirectoryInitializer.getDocsDirectoryPath();

            System.out.print("Enter file name: ");
            String userFileNamePart = scanner.nextLine();

            Path filePath = textFileCreationService.createTextFilePath(docsDirectory, userFileNamePart);

            System.out.println("Enter text for the file (blank line = end):");
            String text = readMultilineText(scanner);

            textFileCreationService.writeTextToFile(filePath, text);

            System.out.println("File created: " + filePath.getFileName());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Input/output error: " + e.getMessage());
        }
    }

    private void handleSearch(Scanner scanner) {
        try {
            docsDirectoryInitializer.ensureDocsDirectoryExists();
            Path docsDirectory = docsDirectoryInitializer.getDocsDirectoryPath();

            System.out.print("Enter a word to search: ");
            String searchWord = scanner.nextLine();

            Pattern pattern = searchWordPatternFactory.buildSearchWordPattern(searchWord);

            List<Path> matchedFiles = textFileSearchService.findTextFilesContainingWord(docsDirectory, pattern);

            System.out.println("Matched files:");
            if (matchedFiles.isEmpty()) {
                System.out.println("Nothing found.");
                return;
            }

            matchedFiles.forEach(path -> System.out.println(" - " + path.getFileName()));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Input/output error: " + e.getMessage());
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