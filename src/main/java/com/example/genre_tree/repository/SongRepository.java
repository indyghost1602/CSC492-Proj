package com.example.genre_tree.repository;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {

    List<Song> findTop10ByGenreOrderByRankingAsc(Genre genre);
}