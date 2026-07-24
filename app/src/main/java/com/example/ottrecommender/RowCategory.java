package com.example.ottrecommender;

import java.util.List;

public class RowCategory {
    private String rowTitle;
    private List<Movie> movieList;

    public RowCategory(String rowTitle, List<Movie> movieList) {
        this.rowTitle = rowTitle;
        this.movieList = movieList;
    }

    public String getRowTitle() { return rowTitle; }
    public List<Movie> getMovieList() { return movieList; }
}