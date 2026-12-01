package com.example.genre_tree;

import com.example.genre_tree.model.Genre;
import com.example.genre_tree.repository.GenreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(GenreRepository genreRepository) {
        return args -> {
            genreRepository.save(
                new Genre(
                    "Blues",
                    "A genre known for expressive vocals and blues scales.",
                    1890
                )
            );

            genreRepository.save(
                new Genre(
                    "Jazz",
                    "A genre influenced by blues, improvisation, and swing.",
                    1910
                )
            );

            genreRepository.save(
                new Genre(
                    "Pop",
                    "A genre known for catchy melodies and commercial appeal.",
                    1950
                )
            );

            genreRepository.save(
                new Genre(
                    "R&B and Soul",
                    "A genre that combines rhythm and blues with soulful vocals.",
                    1940
                )
            );

            genreRepository.save(
                new Genre(
                    "Rock",
                    "A popular genre built around guitars, drums, and strong rhythms.",
                    1950
                )
            );

            genreRepository.save(
                new Genre(
                    "Electronic",
                    "A genre characterized by the use of electronic instruments and digital production techniques.",
                    1970
                )
            );

            genreRepository.save(
                new Genre(
                    "Classical",
                    "A genre characterized by complex structures and traditional instruments.",
                    1750
                )
            );

            genreRepository.save(
                new Genre(
                    "Folk and Americana",
                    "A genre that draws from traditional music and storytelling.",
                    1920
                )
            );

            genreRepository.save(
                new Genre(
                    "Latin",
                    "A genre that encompasses a variety of styles from Latin America, including salsa, merengue, and reggaeton.",
                    1950
                )
            );

            genreRepository.save(
                new Genre(
                    "Reggae",
                    "A genre that originated in Jamaica, characterized by a distinctive rhythmic style.",
                    1960
                )
            );

            genreRepository.save(
                new Genre(
                    "Hip-Hop",
                    "A culture and music genre based on rhythm, rhyme, and sampling.",
                    1970
                )
            );
        };
    }
}