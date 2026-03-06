package com.nkemouo.taskdelegation.models;

public class Comment {
    private String id;
    private String authorName;
    private String text;
    private String timeAgo;
    private int avatarColorRes;

    public Comment(String id, String authorName, String text, String timeAgo, int avatarColorRes) {
        this.id = id;
        this.authorName = authorName;
        this.text = text;
        this.timeAgo = timeAgo;
        this.avatarColorRes = avatarColorRes;
    }

    public String getInitials() {
        if (authorName == null || authorName.isEmpty()) return "??";
        String[] parts = authorName.split(" ");
        if (parts.length >= 2) {
            return String.valueOf(parts[0].charAt(0)) + String.valueOf(parts[1].charAt(0));
        }
        return authorName.substring(0, Math.min(2, authorName.length())).toUpperCase();
    }

    public String getId() { return id; }
    public String getAuthorName() { return authorName; }
    public String getText() { return text; }
    public String getTimeAgo() { return timeAgo; }
    public int getAvatarColorRes() { return avatarColorRes; }
}
