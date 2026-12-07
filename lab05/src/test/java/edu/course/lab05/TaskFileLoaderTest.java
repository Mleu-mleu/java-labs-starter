package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {

    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    @Test
    void loadsValidFile() throws IOException {
        Path file = tempDir.resolve("valid.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertEquals(1, result.getTasks().size());
        assertTrue(result.getErrors().isEmpty());
        assertEquals("T-101", result.getTasks().get(0).getId());
        assertEquals("Prepare release", result.getTasks().get(0).getTitle());
        assertEquals("backend", result.getTasks().get(0).getCategory());
        assertEquals(8, result.getTasks().get(0).getEstimatedHours());
        assertEquals(TaskStatus.READY, result.getTasks().get(0).getStatus());
    }

    @Test
    void loadsCyrillicAndUnicodeText() throws IOException {
        Path file = tempDir.resolve("unicode.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "Т-102;Настройка сервера;инфраструктура;12;IN_PROGRESS"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertEquals(1, result.getTasks().size());
        assertTrue(result.getErrors().isEmpty());
        assertEquals("Настройка сервера", result.getTasks().get(0).getTitle());
        assertEquals("инфраструктура", result.getTasks().get(0).getCategory());
    }

    @Test
    void detectsEmptyField() throws IOException {
        Path file = tempDir.resolve("empty.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;;backend;8;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
        assertEquals("title", result.getErrors().get(0).getField());
    }

    @Test
    void detectsInvalidNumberAndNegativeDomainConstraint() throws IOException {
        Path file = tempDir.resolve("bad_numbers.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Task A;backend;not_a_number;READY",
                "T-102;Task B;backend;-4;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(2, result.getErrors().size());
        assertEquals("estimatedHours", result.getErrors().get(0).getField());
        assertEquals("domain", result.getErrors().get(1).getField());
    }

    @Test
    void detectsUnknownStatus() throws IOException {
        Path file = tempDir.resolve("bad_status.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Task A;backend;5;UNKNOWN_STATUS"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void detectsWrongColumnCount() throws IOException {
        Path file = tempDir.resolve("bad_columns.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Task A;backend;5"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("row", result.getErrors().get(0).getField());
    }

    @Test
    void handlesMixedValidAndInvalidRows() throws IOException {
        Path file = tempDir.resolve("mixed.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Valid 1;backend;4;TODO",
                "T-102;Invalid hours;qa;abc;READY",
                "T-103;Valid 2;frontend;6;DONE"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void throwsDataLoadingExceptionForMissingFile() {
        Path missing = tempDir.resolve("missing.csv");

        DataLoadingException exception = assertThrows(DataLoadingException.class, () -> loader.load(missing));
        assertNotNull(exception.getCause());
        assertInstanceOf(IOException.class, exception.getCause());
    }
    @Test
    void supportsQuotedFieldsWithSemicolonAndEscapedQuotes() throws IOException {
        Path file = tempDir.resolve("quoted.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;\"Fix; build; release\";\"core; backend\";8;READY",
                "T-102;\"Task \"\"Alpha\"\"; v2\";frontend;4;TODO"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertTrue(result.getErrors().isEmpty());
        assertEquals("Fix; build; release", result.getTasks().get(0).getTitle());
        assertEquals("core; backend", result.getTasks().get(0).getCategory());
        assertEquals("Task \"Alpha\"; v2", result.getTasks().get(1).getTitle());
    }

    @Test
    void detectsUnclosedQuoteAsRowError() throws IOException {
        Path file = tempDir.resolve("unclosed.csv");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;\"Unclosed quote;backend;5;READY"
        ), StandardCharsets.UTF_8);

        LoadResult result = loader.load(file);

        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
        assertEquals("row", result.getErrors().get(0).getField());
    }

}
