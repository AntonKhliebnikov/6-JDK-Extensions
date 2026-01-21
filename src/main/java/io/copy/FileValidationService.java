package io.copy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class FileValidationService {
    public void validateExistingRegularFile(Path filePath, String argumentName) throws IOException {
        if (filePath == null) {
            throw new IllegalArgumentException(argumentName + " must not be null");
        }

        if (!Files.exists(filePath)) {
            throw new NoSuchFileException("File does not exist: " + filePath.getFileName());
        }

        if (!Files.isRegularFile(filePath)) {
            throw new IOException("This is not a regular file: " + filePath.getFileName());
        }
    }

    public void ensureParentDirectoryExists(Path targetFilePath) throws IOException {
        if (targetFilePath == null) {
            throw new IllegalArgumentException("targetFilePath must not be null");
        }

        Path parentDirectory = targetFilePath.getParent();
        if (parentDirectory != null) {
            Files.createDirectories(parentDirectory);
        }
    }
}