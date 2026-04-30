package org.example.model;

import java.time.LocalDate;

public class ClientProject {
    private final long projectId;
    private final String clientName;
    private final LocalDate startDate;
    private final LocalDate finishDate;
    private final int monthCount;

    public ClientProject(long projectId, String clientName, LocalDate startDate, LocalDate finishDate, int monthCount) {
        this.projectId = projectId;
        this.clientName = clientName;
        this.startDate = startDate;
        this.finishDate = finishDate;
        this.monthCount = monthCount;
    }

    public long getProjectId() {
        return projectId;
    }

    public String getClientName() {
        return clientName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getFinishDate() {
        return finishDate;
    }

    public int getMonthCount() {
        return monthCount;
    }

    @Override
    public String toString() {
        return "ClientProject{" +
                "projectId=" + projectId +
                ", clientName='" + clientName + '\'' +
                ", startDate=" + startDate +
                ", finishDate=" + finishDate +
                ", monthCount=" + monthCount +
                '}';
    }
}
