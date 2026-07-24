package com.example.ottrecommender;

import java.io.Serializable;

public class Movie implements Serializable {
    private String title;
    private String year;
    private String genre;
    private String actor;
    private String posterName;
    private String streamUrl;
    private String platform;

    public Movie(String title, String year, String genre, String actor, String posterName, String streamUrl, String platform) {
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.actor = actor;
        this.posterName = posterName;
        this.streamUrl = streamUrl;
        this.platform = platform;
    }

    public String getTitle() { return title; }
    public String getYear() { return year; }
    public String getGenre() { return genre; }
    public String getActor() { return actor; }
    public String getPosterName() { return posterName; }
    public String getStreamUrl() { return streamUrl; }
    public String getPlatform() { return platform; }
}