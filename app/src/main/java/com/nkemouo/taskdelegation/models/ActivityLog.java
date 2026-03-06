package com.nkemouo.taskdelegation.models;

public class ActivityLog {
    private String id;
    private String actorName;
    private String action;
    private String type; // TASK, MEMBER, COMMENT
    private String timeAgo;
    private int avatarColorRes;

    public ActivityLog() {}

    public ActivityLog(String id, String actorName, String action,
                       String type, String timeAgo, int avatarColorRes) {
        this.id = id;
        this.actorName = actorName;
        this.action = action;
        this.type = type;
        this.timeAgo = timeAgo;
        this.avatarColorRes = avatarColorRes;
    }

    public String getActorInitials() {
        if (actorName == null || actorName.isEmpty()) return "??";
        String[] parts = actorName.split(" ");
        if (parts.length >= 2) {
            return String.valueOf(parts[0].charAt(0)) + String.valueOf(parts[1].charAt(0));
        }
        return actorName.substring(0, Math.min(2, actorName.length())).toUpperCase();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getActorName() { return actorName; }
    public void setActorName(String actorName) { this.actorName = actorName; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTimeAgo() { return timeAgo; }
    public void setTimeAgo(String timeAgo) { this.timeAgo = timeAgo; }

    public int getAvatarColorRes() { return avatarColorRes; }
    public void setAvatarColorRes(int avatarColorRes) { this.avatarColorRes = avatarColorRes; }
}
