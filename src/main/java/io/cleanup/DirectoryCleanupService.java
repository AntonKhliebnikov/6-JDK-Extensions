package io.cleanup;

import io.common.PathsConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class DirectoryCleanupService {
    public void run()  {
        Path directoryPath = PathsConfig.DOCS_DIRECTORY;
        try (Stream<Path> pathStream = Files.list(directoryPath)) {
            pathStream
                    .filter(Files::isRegularFile)
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                            System.out.println("File deleted: " + path.getFileName());
                        } catch (IOException e) {
                            System.out.println("Failed to delete: " + path.getFileName());
                        }
                    });
        } catch (IOException e) {
            System.out.println("Failed to delete: " + e.getMessage());
        }
    }
}