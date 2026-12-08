package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class TaskStatusTest {

    @Test
    void shouldCountTasksByStatus() {
        ProjectTask t1 = new ProjectTask("1", "API", "Backend", ProjectTask.Status.IN_PROGRESS, 8);
        ProjectTask t2 = new ProjectTask("2", "UI", "Frontend", ProjectTask.Status.DONE, 4);
        ProjectTask t3 = new ProjectTask("3", "БД", "Backend", ProjectTask.Status.IN_PROGRESS, 5);

        List<ProjectTask> tasks = List.of(t1, t2, t3);

        Map<ProjectTask.Status, Integer> result = TaskStatus.countTasksByStatus(tasks);

        assertEquals(2, result.get(ProjectTask.Status.IN_PROGRESS));
        assertEquals(1, result.get(ProjectTask.Status.DONE));
    }

    @Test
    void shouldReturnUniqueCategories() {
        ProjectTask t1 = new ProjectTask("1", "API", "Backend", ProjectTask.Status.IN_PROGRESS, 8);
        ProjectTask t2 = new ProjectTask("2", "UI", "Frontend", ProjectTask.Status.DONE, 4);
        ProjectTask t3 = new ProjectTask("3", "БД", "Backend", ProjectTask.Status.IN_PROGRESS, 5);

        List<ProjectTask> tasks = List.of(t1, t2, t3);

        Set<String> categories = TaskStatus.getUniqueCategories(tasks);

        assertEquals(2, categories.size());
        assertEquals(Set.of("Backend", "Frontend"), categories);
    }

    @Test
    void shouldSortByEffortAndIdWithoutChangingOriginalList() {
        ProjectTask t1 = new ProjectTask("2", "API", "Backend", ProjectTask.Status.IN_PROGRESS, 8);
        ProjectTask t2 = new ProjectTask("1", "UI", "Frontend", ProjectTask.Status.DONE, 8);
        ProjectTask t3 = new ProjectTask("3", "БД", "Backend", ProjectTask.Status.IN_PROGRESS, 4);

        List<ProjectTask> original = List.of(t1, t2, t3);

        List<ProjectTask> sorted = TaskStatus.sortTasksByEffortAndId(original);

        assertNotSame(original, sorted);
        assertEquals(List.of(t3, t2, t1), sorted);
        assertEquals(List.of(t1, t2, t3), original);
    }
}
