package com.example.genre_tree.controller;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.repository.GenreRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GenreController {

    private final GenreRepository genreRepository;

    public GenreController(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @GetMapping("/api/genres")
    public List<Genre> getGenres() {
        return genreRepository.findAll();
    }
}