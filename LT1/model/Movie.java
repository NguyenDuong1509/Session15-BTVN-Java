package Ss15Rikke.LT1.model;

import java.time.LocalDate;

public class Movie {
    private String id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private Double rating;

    public Movie() {
    }

    public Movie(String id, String title, String director, LocalDate releaseDate, Double rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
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

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
    public void show() {
        System.out.println("ID: " + id + "| Titile : "+title + "| Director :"+director+ "| ReleaseDate :"+releaseDate +"| Rating :" + rating);

    }
}
