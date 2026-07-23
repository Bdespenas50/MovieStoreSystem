package com.mycompany.moviestore;

public class Movie {

    private int movieId;
    private String title;
    private String genre;
    private int year;
    private boolean available;

    public Movie(int movieId, String title, String genre, int year, boolean available) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.available = available;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }
}