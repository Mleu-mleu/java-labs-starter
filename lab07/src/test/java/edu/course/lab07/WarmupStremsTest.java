package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class WarmupStreamsTest {

    @Test
    void testProcessStringsNormalAndImmutability() {
        List<String> ist = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(ist);

        List<String> result = WarmupStreams.normalizeAndSort(ist);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, ist, "Исходный список не должен измениться после обработки");
    }

    @Test
    void testProcessStringsEmptyAndBlankOnly() {
        List<String> ist = new ArrayList<>(List.of("", "   ", "\t"));
        List<String> copy = new ArrayList<>(ist);

        List<String> result = WarmupStreams.normalizeAndSort(ist);

        assertTrue(result.isEmpty());
        assertEquals(copy, ist);
    }

    @Test
    void testProcessStringsEmptyList() {
        List<String> ist = new ArrayList<>();

        List<String> result = WarmupStreams.normalizeAndSort(ist);

        assertTrue(result.isEmpty());
    }
}
