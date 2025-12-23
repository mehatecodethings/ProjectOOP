package main.java.com.app.processor.model;

import java.time.LocalDateTime;

public class NewsPostCleaned {
    private String url;
    private String title;
    private String content;
    private LocalDateTime publishedTime;
    private String keyword;
    private boolean isReliable; // Đánh giá độ tin cậy của bài viết

    // Getters và Setters
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDateTime getPublishedTime() { return publishedTime; }
    public void setPublishedTime(LocalDateTime publishedTime) { this.publishedTime = publishedTime; }
    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public boolean isReliable() { return isReliable; }
    public void setReliable(boolean reliable) { isReliable = reliable; }
}