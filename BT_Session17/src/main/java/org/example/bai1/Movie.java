package org.example.bai1;

public class Movie {
    private int id;
    private String title;
    private String director;
    private int year;

    public Movie(int id, String title, String director, int year) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.year = year;
    }

    // Getters và Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDirector() { return director; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format("ID: %d | Tên phim: %s | Đạo diễn: %s | Năm: %d", id, title, director, year);
    }
}
