package io.names;

import io.common.PathsConfig;
import lombok.Getter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Getter
public class NamesFilePathProvider {
    private final Path namesFilePath;

    public NamesFilePathProvider() {
        this.namesFilePath = PathsConfig.NAMES_FILE;
    }

    public void ensureNamesFileDirectoryExists() throws IOException {
        Files.createDirectories(PathsConfig.NAMES_FILE.getParent());
    }
}