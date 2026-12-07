package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RepositoryTest {

    @Test
    void shouldSaveFindAndPreserveInsertionOrder() {
        Repository<String, ProjectTask> repo = new Repository<>();
        ProjectTask t1 = new ProjectTask("1", "API", "Backend", "NEW", 5);
        ProjectTask t2 = new ProjectTask("2", "UI", "Frontend", "DONE", 3);
        repo.save(t1.getId(), t1);
        repo.save(t2.getId(), t2);
        assertEquals(2, repo.size());
        Optional<ProjectTask> found = repo.findById("1");
        assertTrue(found.isPresent());
        assertEquals(t1, found.get());
        assertTrue(repo.findById("UNKNOWN").isEmpty());
        assertEquals(List.of(t1, t2), repo.findAll());
    }

    @Test
    void shouldDeleteById() {
        Repository<Integer, String> repo = new Repository<>();
        repo.save(1, "Первый");
        assertTrue(repo.deleteById(1));
        assertFalse(repo.deleteById(1));
        assertEquals(0, repo.size());
    }
}
