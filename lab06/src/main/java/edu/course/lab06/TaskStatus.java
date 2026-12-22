package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskStatus {
    public static Map<ProjectTask.Status, Integer> countTasksByStatus(List<ProjectTask> tasks) {
        Map<ProjectTask.Status, Integer> map = new HashMap<>();
        for (ProjectTask task : tasks) {
            ProjectTask.Status status = task.getStatus();
            if (map.containsKey(status)) {
                map.put(status, map.get(status) + 1);
            } else {
                map.put(status, 1);
            }
        }
        return map;
    }

    public static Set<String> getUniqueCategories(List<ProjectTask> tasks) {
        Set<String> category = new HashSet<>();
        for (ProjectTask task : tasks) {
            category.add(task.getCategory());
        }
        return category;
    }
    public static List<ProjectTask> sortTasksByEffortAndId(List<ProjectTask> tasks) {
        List<ProjectTask> sortedList = new ArrayList<>(tasks);
        Comparator<ProjectTask> comparator = new Comparator<ProjectTask>() {
            @Override
            public int compare(ProjectTask t1, ProjectTask t2) {
                int effortCompare = Integer.compare(t1.getEffort(), t2.getEffort());
                if (effortCompare != 0) {
                    return effortCompare;
                }
                return t1.getId().compareTo(t2.getId());
            }
        };
        sortedList.sort(comparator);
        return sortedList;
    }


}
