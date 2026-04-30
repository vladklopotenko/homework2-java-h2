package org.example.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class SqlFileReader {
    private SqlFileReader() {
    }

    public static String read(String fileName) {
        try {
            return Files.readString(Path.of("sql", fileName), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Can not read SQL file: " + fileName, e);
        }
    }
}
