package io.copy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileContentVerifier {
    private final FileValidationService fileValidationService;

    public FileContentVerifier(FileValidationService fileValidationService) {
        this.fileValidationService = fileValidationService;
    }

    public boolean areFilesEqual(Path firstFilePath, Path secondFilePath) throws IOException {
        fileValidationService.validateExistingRegularFile(firstFilePath, "firstFilePath");
        fileValidationService.validateExistingRegularFile(secondFilePath, "secondFilePath");

        return Files.mismatch(firstFilePath, secondFilePath) == -1;
    }

    public long findFirstMismatchIndex(Path firstFilePath, Path secondFilePath) throws IOException {
        fileValidationService.validateExistingRegularFile(firstFilePath, "firstFilePath");
        fileValidationService.validateExistingRegularFile(secondFilePath, "secondFilePath");

        return Files.mismatch(firstFilePath, secondFilePath);
    }
}
