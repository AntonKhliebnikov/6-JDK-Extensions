package io.text;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

public class TextFileCreationService {
    public Path createTextFilePath(Path directoryPath, String userFileNamePart) {
        String safeNamePart = userFileNamePart.trim();

        if (safeNamePart.isBlank()) {
            throw new IllegalArgumentException("File name part must not be blank.");
        }

        String generatedFileName = UUID.randomUUID() + "_" + safeNamePart + ".txt";
        return directoryPath.resolve(generatedFileName);
    }

    public void writeTextToFile(Path filePath, String text) throws IOException {
        Files.writeString(
                filePath,
                text,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
    }
}