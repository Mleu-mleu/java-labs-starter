package edu.course.lab07;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {
    public List<TaskItem> filterByStatus(List<TaskItem> ist, String targetStatus) {
        return ist.stream()
                .filter(task -> targetStatus != null && targetStatus.equalsIgnoreCase(task.status()))
                .toList();
    }
    public List<String> getNormalizedCategories(List<TaskItem> ist) {
        return ist.stream()
                .map(TaskItem::category)
                .filter(cat -> cat != null && !cat.isBlank())
                .map(cat -> cat.trim().toLowerCase())
                .distinct()
                .sorted()
                .toList();
    }
    public Map<String, Long> countByCategory(List<TaskItem> ist) {
        return ist.stream()
                .filter(task -> task.category() != null && !task.category().isBlank())
                .collect(Collectors.groupingBy(
                        task -> task.category().trim().toLowerCase(),
                        Collectors.counting()
                ));
    }
    public Optional<TaskItem> findMaxEffortTask(List<TaskItem> ist) {
        return ist.stream()
                .max(Comparator.comparingInt(TaskItem::effortHours));
    }
    public List<TaskItem> sortByEffortDescThenTitle(List<TaskItem> ist) {
        return ist.stream()
                .sorted(Comparator.comparingInt(TaskItem::effortHours).reversed()
                        .thenComparing(TaskItem::title))
                .toList();
    }
    public Map<String, Double> averageEffortByCategory(List<TaskItem> ist) {
        return ist.stream()
                .filter(task -> task.category() != null && !task.category().isBlank())
                .collect(Collectors.groupingBy(
                        task -> task.category().trim().toLowerCase(),
                        Collectors.averagingInt(TaskItem::effortHours)
                ));
    }
}
