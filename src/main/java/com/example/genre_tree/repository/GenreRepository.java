package com.example.genre_tree.repository;

import com.example.genre_tree.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}