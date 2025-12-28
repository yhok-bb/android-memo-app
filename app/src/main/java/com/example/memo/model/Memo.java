package com.example.memo.model;

import java.util.UUID;

public class Memo {
    private String id;
    private String title;
    private String content;
    private long timestamp;

    public Memo(String title, String content) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.content = content;
        this.timestamp = System.currentTimeMillis();
    }

    public Memo() {
    }

    public boolean isValid() {
        return title != null && !title.trim().isEmpty();
    }

    public String getFormattedDate() {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy/MM/dd HH:mm:ss", java.util.Locale.JAPAN);
        return sdf.format(new java.util.Date(timestamp));
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
