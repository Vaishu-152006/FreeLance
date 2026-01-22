package com.wipro.fpts.entity;

public class Project {
    private String projectId;
    private String clientId;
    private String title;
    private String description;
    private double budget;
    private double amountReceived;
    private String status;

    public Project(String projectId, String clientId, String title,String description, double budget,double amountReceived, String status) {
        this.projectId = projectId;
        this.clientId = clientId;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.amountReceived = amountReceived;
        this.status = status;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getClientId() {
        return clientId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public double getAmountReceived() {
        return amountReceived;
    }

    public void setAmountReceived(double amountReceived) {
        this.amountReceived = amountReceived;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
