package com.example.genre_tree.model;

import jakarta.persistence.*;

@Entity
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String artist;
    private Integer ranking;
    private Integer releaseYear;

    @ManyToOne
    @JoinColumn(name = "genre_id")
    private Genre genre;

    public Song() {
    }

    public Song(String title, String artist, Integer ranking,
                Integer releaseYear, Genre genre) {
        this.title = title;
        this.artist = artist;
        this.ranking = ranking;
        this.releaseYear = releaseYear;
        this.genre = genre;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public Integer getRanking() {
        return ranking;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public Genre getGenre() {
        return genre;
    }
}