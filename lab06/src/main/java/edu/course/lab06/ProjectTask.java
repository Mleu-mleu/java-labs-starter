package edu.course.lab06;

import java.util.Objects;

public class ProjectTask {
    private String id;
    private String title;
    private String category;
    private String status;
    private int effort;

    public ProjectTask(String id, String title, String category, String status, int effort) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.status = status;
        this.effort = effort;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public int getEffort() {
        return effort;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ProjectTask that = (ProjectTask) o;
        return effort == that.effort && Objects.equals(id, that.id) && Objects.equals(title, that.title) && Objects.equals(category, that.category) && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, category, status, effort);
    }
}
