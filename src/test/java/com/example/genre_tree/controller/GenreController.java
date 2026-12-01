package com.example.genre_tree.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GenreController {

    @GetMapping("/api/genres")
    public List<String> getGenres() {
        return List.of(
                "Blues",
                "Jazz",
                "Rock",
                "Hip-Hop",
                "Electronic",
                "R&B and Soul",
                "Country",
                "Classical",
                "Folk",
                "Latin",
                "Pop"
        );
    }
}