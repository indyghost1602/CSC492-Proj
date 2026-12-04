package com.example.genre_tree.controller;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.repository.GenreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.genre_tree.model.GenreTreeNode;
import java.util.Comparator;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@CrossOrigin(origins = "*")
public class GenreController {

    private final GenreRepository genreRepository;

    public GenreController(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @GetMapping
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    @GetMapping("/{id}")
    public Genre getGenreById(@PathVariable Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Genre not found"
                ));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Genre createGenre(@RequestBody Genre genre) {
        return genreRepository.save(genre);
    }

    @PutMapping("/{id}")
    public Genre updateGenre(
            @PathVariable Long id,
            @RequestBody Genre updatedGenre) {

        Genre genre = getGenreById(id);

        genre.setName(updatedGenre.getName());
        genre.setDescription(updatedGenre.getDescription());
        genre.setOriginYear(updatedGenre.getOriginYear());

        return genreRepository.save(genre);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGenre(@PathVariable Long id) {
        Genre genre = getGenreById(id);
        genreRepository.delete(genre);
     }

    @GetMapping("/tree")
    public GenreTreeNode getGenreTree() {
    Genre root = genreRepository.findByParentIsNullOrderByNameAsc()
            .stream()
            .filter(genre -> genre.getName().equals("Music"))
            .findFirst()
            .orElseThrow(() -> new RuntimeException(
                    "Music root genre was not found"
            ));

            return GenreTreeNode.from(root);
    }

}
