package com.example.genre_tree.controller;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.model.Song;
import com.example.genre_tree.repository.GenreRepository;
import com.example.genre_tree.repository.SongRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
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
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Genre not found"
                ));

        return songRepository.findTop10ByGenreOrderByRankingAsc(genre);
    }

    @GetMapping("/songs")
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    @GetMapping("/songs/{id}")
    public Song getSongById(@PathVariable Long id) {
        return songRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Song not found"
                ));
    }

    @PostMapping("/songs")
    @ResponseStatus(HttpStatus.CREATED)
    public Song createSong(@RequestBody Song song) {
        return songRepository.save(song);
    }

    @DeleteMapping("/songs/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSong(@PathVariable Long id) {
        Song song = getSongById(id);
        songRepository.delete(song);
    }
}