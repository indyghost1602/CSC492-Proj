package com.example.genre_tree.repository;

import com.example.genre_tree.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GenreRepository extends JpaRepository<Genre, Long> {

    List<Genre> findByParentIsNullOrderByNameAsc();

    Optional<Genre> findByName(String name);
}