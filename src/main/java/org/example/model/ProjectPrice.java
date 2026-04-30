package org.example.model;

public class ProjectPrice {
    private final long projectId;
    private final long price;

    public ProjectPrice(long projectId, long price) {
        this.projectId = projectId;
        this.price = price;
    }

    public long getProjectId() {
        return projectId;
    }

    public long getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "ProjectPrice{" +
                "projectId=" + projectId +
                ", price=" + price +
                '}';
    }
}
