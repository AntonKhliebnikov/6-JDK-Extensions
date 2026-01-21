package io.common;

import java.nio.file.Path;

public final class PathsConfig {
    public static final Path UPLOADED_DIRECTORY = Path.of("uploaded");
    public static final Path DOCS_DIRECTORY = UPLOADED_DIRECTORY.resolve("docs");
    public static final Path NAMES_FILE = DOCS_DIRECTORY.resolve("names.txt");
    public static final Path SOURCE_FILE = DOCS_DIRECTORY.resolve("poem.txt");
    public static final Path TARGET_FILE = DOCS_DIRECTORY.resolve("target_copy.txt");

    private PathsConfig() {
    }
}