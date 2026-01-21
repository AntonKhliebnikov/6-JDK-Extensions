package io.text;

import io.common.PathsConfig;
import lombok.Getter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Getter
public class DocsDirectoryInitializer {
    private final Path docsDirectoryPath;

    public DocsDirectoryInitializer() {
        this.docsDirectoryPath = PathsConfig.DOCS_DIRECTORY;
    }

    public void ensureDocsDirectoryExists() throws IOException {
        Files.createDirectories(PathsConfig.DOCS_DIRECTORY);
    }
}