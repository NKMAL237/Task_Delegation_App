package com.nkemouo.taskdelegation.models;

import java.util.Date;

public class Task {
    private String id;
    private String title;
    private String description;
    private String assignedToId;
    private String assignedToName;
    private String createdById;
    private String createdByName;
    private String priority; // HIGH, MEDIUM, LOW
    private String status;   // TODO, IN_PROGRESS, DONE, OVERDUE
    private String dueDate;
    private String createdDate;
    private int progressPercent;
    private String tags;

    public Task() {}

    public Task(String id, String title, String description, String assignedToName,
                String createdByName, String priority, String status,
                String dueDate, String createdDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.assignedToName = assignedToName;
        this.createdByName = createdByName;
        this.priority = priority;
        this.status = status;
        this.dueDate = dueDate;
        this.createdDate = createdDate;
        this.progressPercent = 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAssignedToId() { return assignedToId; }
    public void setAssignedToId(String assignedToId) { this.assignedToId = assignedToId; }

    public String getAssignedToName() { return assignedToName; }
    public void setAssignedToName(String assignedToName) { this.assignedToName = assignedToName; }

    public String getCreatedById() { return createdById; }
    public void setCreatedById(String createdById) { this.createdById = createdById; }

    public String getCreatedByName() { return createdByName; }
    public void setCreatedByName(String createdByName) { this.createdByName = createdByName; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    public int getProgressPercent() { return progressPercent; }
    public void setProgressPercent(int progressPercent) { this.progressPercent = progressPercent; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    // Helper: Get initials of assignee
    public String getAssigneeInitials() {
        if (assignedToName == null || assignedToName.isEmpty()) return "??";
        String[] parts = assignedToName.split(" ");
        if (parts.length >= 2) {
            return String.valueOf(parts[0].charAt(0)) + String.valueOf(parts[1].charAt(0));
        }
        return assignedToName.substring(0, Math.min(2, assignedToName.length())).toUpperCase();
    }
}
