package com.tablemanager.utility;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FileExistsException;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileUtility {

    private static final String OUTPUT_DIR = "resources/output";

    // Creates a new file in the resources/output folder
    public static File createFile(String fileName) throws IOException {
        if (!fileName.toLowerCase().endsWith(".txt")) {
            fileName += ".txt";
        }

        File file = new File(OUTPUT_DIR, fileName);

        if (file.exists()) {
            throw new FileExistsException("File already exists: " + file.getAbsolutePath());
        }

        // Ensure the output folder exists
        FileUtils.forceMkdirParent(file);

        // Create the file itself
        FileUtils.touch(file);

        return file;
    }

    // Check if file exists in the resources/output folder
    public static boolean fileExists(String fileName) {
        File file = new File(OUTPUT_DIR, fileName);
        return file.exists() && file.isFile();
    }

    // Validate that file exists in the resources/output folder
    public static File validateFile(String fileName) throws IOException {
        File file = new File(OUTPUT_DIR, fileName);
        if (!fileExists(fileName)) {
            throw new IOException("File not found: " + file.getAbsolutePath());
        }
        return file;
    }

    // Read file from resources/output folder
    public static List<String> readFile(String fileName) throws IOException {
        File file = validateFile(fileName);
        return FileUtils.readLines(file, StandardCharsets.UTF_8);
    }

    // Write lines to a file in resources/output folder
    public static void writeFile(String fileName, List<String> lines) throws IOException {
        File file = new File(OUTPUT_DIR, fileName);
        FileUtils.forceMkdirParent(file);
        FileUtils.writeLines(file, lines);
    }

    // Write text content to a file in resources/output folder
    public static void writeToOutputFile(String fileName, String content) throws IOException {
        File file = new File(OUTPUT_DIR, fileName);
        FileUtils.forceMkdirParent(file);
        FileUtils.write(file, content, StandardCharsets.UTF_8);
    }
}