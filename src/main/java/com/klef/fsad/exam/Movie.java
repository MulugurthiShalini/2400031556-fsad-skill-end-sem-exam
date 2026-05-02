package com.klef.fsad.exam;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Movie Entity Class for Hibernate ORM
 * Represents a movie record in the database
 */
@Entity
@Table(name = "movies")
public class Movie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private int id;
    
    @Column(name = "movie_name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "release_date")
    private String date;
    
    @Column(name = "movie_status", length = 50)
    private String status;
    
    @Column(name = "genre", length = 50)
    private String genre;
    
    @Column(name = "director", length = 100)
    private String director;
    
    @Column(name = "duration")
    private int duration; // in minutes
    
    @Column(name = "rating")
    private double rating;
    
    @Column(name = "language", length = 50)
    private String language;
    
    // Default Constructor
    public Movie() {
    }
    
    // Constructor with basic parameters
    public Movie(String name, String date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }
    
    // Constructor with all parameters
    public Movie(String name, String date, String status, String genre, 
                 String director, int duration, double rating, String language) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.genre = genre;
        this.director = director;
        this.duration = duration;
        this.rating = rating;
        this.language = language;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public String getDirector() {
        return director;
    }
    
    public void setDirector(String director) {
        this.director = director;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public double getRating() {
        return rating;
    }
    
    public void setRating(double rating) {
        this.rating = rating;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    // toString method
    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", date='" + date + '\'' +
                ", status='" + status + '\'' +
                ", genre='" + genre + '\'' +
                ", director='" + director + '\'' +
                ", duration=" + duration +
                ", rating=" + rating +
                ", language='" + language + '\'' +
                '}';
    }
}
