package io.listing;

import io.common.PathsConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class FileExtensionSearchService {
    public void run() {
        Path directoryPath = PathsConfig.UPLOADED_DIRECTORY;
        try (Stream<Path> pathStream = Files.walk(directoryPath)) {
            pathStream
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString().endsWith(".txt"))
                    .forEach(path -> System.out.println(" - " + path));
        } catch (IOException e) {
            System.out.println("Bypass error: " + e.getMessage());
        }
    }
}