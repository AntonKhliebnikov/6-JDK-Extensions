package io.copy;

import io.common.PathsConfig;

import java.nio.file.Path;

public class CopyFilePathProvider {
    public Path getSourceFilePath() {
        return PathsConfig.SOURCE_FILE;
    }

    public Path getTargetFilePath() {
        return PathsConfig.TARGET_FILE;
    }
}