package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class TaskFileLoader {

    private static final String EXPECTED_HEADER = "id;title;category;estimatedHours;status";
    private static final int EXPECTED_COLUMNS = 5;

    public LoadResult load(Path path) {
        if (path == null) {
            throw new DataLoadingException("Path cannot be null");
        }

        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException cause) {
            throw new DataLoadingException("Cannot read " + path, cause);
        }

        if (lines.isEmpty()) {
            throw new DataLoadingException("File is empty: " + path);
        }

        String header = lines.get(0).trim();
        if (!EXPECTED_HEADER.equals(header)) {
            throw new DataLoadingException("Invalid header: " + header);
        }

        List<ProjectTask> validTasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            int lineNumber = i + 1;
            String rawLine = lines.get(i);

            if (rawLine.isBlank()) {
                continue;
            }

            List<String> parts;
            try {
                parts = parseLine(rawLine, ';');
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(lineNumber, "row", e.getMessage()));
                continue;
            }

            if (parts.size() != EXPECTED_COLUMNS) {
                errors.add(new ValidationError(lineNumber, "row",  "Expected " + EXPECTED_COLUMNS + " columns, got " + parts.size()));
                continue;
            }

            String id = parts.get(0).trim();
            String title = parts.get(1).trim();
            String category = parts.get(2).trim();
            String hoursStr = parts.get(3).trim();
            String statusStr = parts.get(4).trim();

            if (id.isEmpty()) {
                errors.add(new ValidationError(lineNumber, "id", "ID is empty"));
                continue;
            }
            if (title.isEmpty()) {
                errors.add(new ValidationError(lineNumber, "title", "Title is empty"));
                continue;
            }
            if (category.isEmpty()) {
                errors.add(new ValidationError(lineNumber, "category", "Category is empty"));
                continue;
            }

            int estimatedHours;
            try {
                estimatedHours = Integer.parseInt(hoursStr);
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(lineNumber, "estimatedHours", "Invalid integer: " + hoursStr));
                continue;
            }

            TaskStatus status;
            try {
                status = TaskStatus.valueOf(statusStr);
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(lineNumber, "status", "Unknown status: " + statusStr));
                continue;
            }

            try {
                ProjectTask task = new ProjectTask(id, title, category, estimatedHours, status);
                validTasks.add(task);
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(lineNumber, "domain", e.getMessage()));
            }
        }

        return new LoadResult(validTasks, errors);
    }

    private List<String> parseLine(String line, char delimiter) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    currentField.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (ch == delimiter && !inQuotes) {
                fields.add(currentField.toString());
                currentField.setLength(0);
            } else {
                currentField.append(ch);
            }
        }

        if (inQuotes) {
            throw new IllegalArgumentException("Unclosed double quote in line");
        }

        fields.add(currentField.toString());
        return fields;
    }
}
