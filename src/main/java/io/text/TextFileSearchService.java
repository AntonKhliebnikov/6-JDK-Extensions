package io.text;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class TextFileSearchService {
    public List<Path> findTextFilesContainingWord(Path directoryPath, Pattern searchWordPattern) throws IOException {
        try (Stream<Path> paths = Files.walk(directoryPath)) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .filter(path -> fileContainsWord(path, searchWordPattern))
                    .toList();
        }
    }

    private boolean fileContainsWord(Path filePath, Pattern searchWordPattern) {
        try (Stream<String> lines = Files.lines(filePath, StandardCharsets.UTF_8)) {
            return lines.anyMatch(line -> searchWordPattern.matcher(line).find());
        } catch (IOException e) {
            System.out.println("Failed to read file: " + filePath.getFileName());
            return false;
        }
    }
}