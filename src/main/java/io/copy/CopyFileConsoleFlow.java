package io.copy;

import java.io.IOException;
import java.nio.file.Path;

public class CopyFileConsoleFlow {
    private final CopyFileService copyFileService;
    private final FileContentVerifier fileContentVerifier;
    private final CopyFilePathProvider copyFilePathProvider;

    public CopyFileConsoleFlow() {
        FileValidationService fileValidationService = new FileValidationService();
        this.copyFileService = new CopyFileService(fileValidationService);
        this.fileContentVerifier = new FileContentVerifier(fileValidationService);
        this.copyFilePathProvider = new CopyFilePathProvider();
    }

    public void run() {
        Path sourceFile = copyFilePathProvider.getSourceFilePath();
        Path targetFile = copyFilePathProvider.getTargetFilePath();

        try {
            copyFileService.copyFile(sourceFile, targetFile);
            System.out.println("Copy completed.");

            boolean equal = fileContentVerifier.areFilesEqual(sourceFile, targetFile);

            if (equal) {
                System.out.println("Verification passed: target file content matches the source file.");
            } else {
                long mismatchIndex = fileContentVerifier.findFirstMismatchIndex(sourceFile, targetFile);
                System.out.println("Verification failed: files are different.");
                System.out.println("First mismatch byte index: " + mismatchIndex);
            }
        } catch (IOException e) {
            System.out.println("Input/output error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}