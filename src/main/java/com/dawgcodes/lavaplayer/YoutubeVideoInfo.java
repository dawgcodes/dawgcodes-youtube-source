package com.dawgcodes.lavaplayer;

public class YoutubeVideoInfo {
    private final String videoId;
    private final String title;
    private final String author;
    private final long lengthSeconds;

    public YoutubeVideoInfo(String videoId, String title, String author, long lengthSeconds) {
        this.videoId = videoId;
        this.title = title;
        this.author = author;
        this.lengthSeconds = lengthSeconds;
    }

    public String getVideoId() {
        return videoId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public long getLengthSeconds() {
        return lengthSeconds;
    }
}
