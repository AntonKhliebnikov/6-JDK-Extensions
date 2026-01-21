package io.copy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class CopyFileService {
    private final FileValidationService fileValidationService;

    public CopyFileService(FileValidationService fileValidationService) {
        this.fileValidationService = fileValidationService;
    }

    public void copyFile(Path sourceFilePath, Path targetFilePath) throws IOException {
        fileValidationService.validateExistingRegularFile(sourceFilePath, "sourceFilePath");
        fileValidationService.ensureParentDirectoryExists(targetFilePath);

        Files.copy(sourceFilePath, targetFilePath, StandardCopyOption.REPLACE_EXISTING);
    }
}
