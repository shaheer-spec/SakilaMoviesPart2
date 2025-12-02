package com.pluralsight.model;

public class Film {
    private int filmID;
    private String title;
    private String description;
    private int releaseYear;
    private int length;

    public Film(int filmID, String title, String description, int releaseYear, int length) {
        this.filmID = filmID;
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.length = length;
    }

    public int getFilmID() {
        return filmID;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public int getLength() {
        return length;
    }

    @Override
    public String toString() {
        return  "Film\n" +
                "-----\n" +
                "filmId: " + filmID + "\n" +
                "title: " + title + "\n" +
                "description: " + description + "\n" +
                "releaseYear: " + releaseYear + "\n" +
                "length: " + length + "\n";
    }
}
