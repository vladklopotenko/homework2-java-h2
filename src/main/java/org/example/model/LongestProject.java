package org.example.model;

public class LongestProject {
    private final long projectId;
    private final int monthCount;

    public LongestProject(long projectId, int monthCount) {
        this.projectId = projectId;
        this.monthCount = monthCount;
    }

    public long getProjectId() {
        return projectId;
    }

    public int getMonthCount() {
        return monthCount;
    }

    @Override
    public String toString() {
        return "LongestProject{" +
                "projectId=" + projectId +
                ", monthCount=" + monthCount +
                '}';
    }
}
