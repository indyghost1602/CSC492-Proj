package com.example.genre_tree.controller;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.model.Song;
import com.example.genre_tree.repository.GenreRepository;
import com.example.genre_tree.repository.SongRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SongController {

    private final GenreRepository genreRepository;
    private final SongRepository songRepository;

    public SongController(
            GenreRepository genreRepository,
            SongRepository songRepository) {
        this.genreRepository = genreRepository;
        this.songRepository = songRepository;
    }

    @GetMapping("/genres/{genreId}/songs")
    public List<Song> getSongsByGenre(@PathVariable Long genreId) {
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new RuntimeException("Genre not found"));

        return songRepository.findByGenreOrderByRankingAsc(genre);
    }
}
