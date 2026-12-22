package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    void testEmptyList() {
        List<TaskItem> empty = List.of();
        assertTrue(analytics.filterByStatus(empty, "OPEN").isEmpty());
        assertTrue(analytics.getNormalizedCategories(empty).isEmpty());
        assertTrue(analytics.countByCategory(empty).isEmpty());
        assertTrue(analytics.findMaxEffortTask(empty).isEmpty());
        assertTrue(analytics.sortByEffortDescThenTitle(empty).isEmpty());
        assertTrue(analytics.averageEffortByCategory(empty).isEmpty());
    }

    @Test
    void testSingleElement() {
        TaskItem single = new TaskItem("OPEN", " Backend ", "Setup Database", 6);
        List<TaskItem> tasks = List.of(single);
        assertEquals(List.of(single), analytics.filterByStatus(tasks, "OPEN"));
        assertTrue(analytics.filterByStatus(tasks, "DONE").isEmpty());
        assertEquals(List.of("backend"), analytics.getNormalizedCategories(tasks));
        assertEquals(Map.of("backend", 1L), analytics.countByCategory(tasks));
        Optional<TaskItem> maxTask = analytics.findMaxEffortTask(tasks);
        assertTrue(maxTask.isPresent());
        assertEquals(single, maxTask.orElseThrow());
        assertEquals(List.of(single), analytics.sortByEffortDescThenTitle(tasks));
        assertEquals(6.0, analytics.averageEffortByCategory(tasks).get("backend"), 0.001);
    }

    @Test
    void testMultipleStatusesAndGroups() {
        TaskItem t1 = new TaskItem("OPEN", "Backend", "Auth API", 8);
        TaskItem t2 = new TaskItem("DONE", " backend ", "User Profile", 4);
        TaskItem t3 = new TaskItem("OPEN", "Frontend", "Login Form", 5);
        TaskItem t4 = new TaskItem("IN_PROGRESS", "DevOps", "CI/CD Pipeline", 12);
        TaskItem t5 = new TaskItem("DONE", "FRONTEND", "Dashboard", 7);
        List<TaskItem> tasks = List.of(t1, t2, t3, t4, t5);
        assertEquals(List.of(t1, t3), analytics.filterByStatus(tasks, "OPEN"));
        assertEquals(List.of(t2, t5), analytics.filterByStatus(tasks, "DONE"));
        assertTrue(analytics.filterByStatus(tasks, "CANCELLED").isEmpty());
        assertEquals(List.of("backend", "devops", "frontend"), analytics.getNormalizedCategories(tasks));
        Map<String, Long> counts = analytics.countByCategory(tasks);
        assertEquals(3, counts.size());
        assertEquals(2L, counts.get("backend"));
        assertEquals(2L, counts.get("frontend"));
        assertEquals(1L, counts.get("devops"));
        Map<String, Double> averages = analytics.averageEffortByCategory(tasks);
        assertEquals(6.0, averages.get("backend"), 0.001);
        assertEquals(6.0, averages.get("frontend"), 0.001);
        assertEquals(12.0, averages.get("devops"), 0.001);
    }

    @Test
    void testSortingWithEqualPrimaryKeys() {
        TaskItem t1 = new TaskItem("OPEN", "Backend", "Zebra Service", 8);
        TaskItem t2 = new TaskItem("OPEN", "Backend", "Alpha Service", 8);
        TaskItem t3 = new TaskItem("OPEN", "Backend", "Middle Service", 8);
        TaskItem t4 = new TaskItem("OPEN", "DevOps", "Heavy Task", 15);
        TaskItem t5 = new TaskItem("OPEN", "Frontend", "Light Task", 2);
        List<TaskItem> tasks = List.of(t1, t2, t3, t4, t5);
        List<TaskItem> sorted = analytics.sortByEffortDescThenTitle(tasks);
        assertEquals(List.of(t4, t2, t3, t1, t5), sorted);
    }

    @Test
    void testFindMaxEffortTaskPresentAndEmpty() {
        Optional<TaskItem> emptyResult = analytics.findMaxEffortTask(List.of());
        assertTrue(emptyResult.isEmpty());
        TaskItem small = new TaskItem("OPEN", "QA", "Smoke test", 2);
        TaskItem large = new TaskItem("OPEN", "Backend", "Core engine", 20);
        TaskItem medium = new TaskItem("DONE", "Frontend", "UI kit", 10);
        Optional<TaskItem> presentResult = analytics.findMaxEffortTask(List.of(small, large, medium));
        assertTrue(presentResult.isPresent());
        assertEquals(large, presentResult.orElseThrow());
    }

    @Test
    void testInputListIsNotMutated() {
        TaskItem t1 = new TaskItem("OPEN", "Backend", "Task B", 10);
        TaskItem t2 = new TaskItem("DONE", "Frontend", "Task A", 5);
        TaskItem t3 = new TaskItem("OPEN", "DevOps", "Task C", 15);
        List<TaskItem> original = new ArrayList<>(List.of(t1, t2, t3));
        List<TaskItem> snapshot = new ArrayList<>(original);
        analytics.filterByStatus(original, "OPEN");
        analytics.getNormalizedCategories(original);
        analytics.countByCategory(original);
        analytics.findMaxEffortTask(original);
        analytics.sortByEffortDescThenTitle(original);
        analytics.averageEffortByCategory(original);
        assertEquals(snapshot, original, "Методы аналитики не должны изменять входной список");
    }
}
