package com.nkemouo.taskdelegation.models;

public class TeamMember {
    private String id;
    private String name;
    private String role;
    private String email;
    private int tasksAssigned;
    private int tasksCompleted;
    private int avatarColorRes;

    public TeamMember() {}

    public TeamMember(String id, String name, String role, String email,
                      int tasksAssigned, int tasksCompleted, int avatarColorRes) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
        this.tasksAssigned = tasksAssigned;
        this.tasksCompleted = tasksCompleted;
        this.avatarColorRes = avatarColorRes;
    }

    public String getInitials() {
        if (name == null || name.isEmpty()) return "??";
        String[] parts = name.split(" ");
        if (parts.length >= 2) {
            return String.valueOf(parts[0].charAt(0)) + String.valueOf(parts[1].charAt(0));
        }
        return name.substring(0, Math.min(2, name.length())).toUpperCase();
    }

    public int getCompletionPercent() {
        if (tasksAssigned == 0) return 0;
        return (int) ((tasksCompleted / (float) tasksAssigned) * 100);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getTasksAssigned() { return tasksAssigned; }
    public void setTasksAssigned(int tasksAssigned) { this.tasksAssigned = tasksAssigned; }

    public int getTasksCompleted() { return tasksCompleted; }
    public void setTasksCompleted(int tasksCompleted) { this.tasksCompleted = tasksCompleted; }

    public int getAvatarColorRes() { return avatarColorRes; }
    public void setAvatarColorRes(int avatarColorRes) { this.avatarColorRes = avatarColorRes; }
}
