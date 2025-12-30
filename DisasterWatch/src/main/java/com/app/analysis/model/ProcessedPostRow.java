package main.java.com.app.analysis.model;

import java.time.LocalDateTime;

public class ProcessedPostRow {

    private final String title;
    private final LocalDateTime publishedTime;
    private final String damageType;
    private final String region;

    public ProcessedPostRow(
            String title,
            LocalDateTime publishedTime,
            String damageType,
            String region
    ) {
        this.title = title;
        this.publishedTime = publishedTime;
        this.damageType = damageType;
        this.region = region;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getPublishedTime() {
        return publishedTime;
    }

    public String getDamageType() {
        return damageType;
    }

    public String getRegion() {
        return region;
    }
}
