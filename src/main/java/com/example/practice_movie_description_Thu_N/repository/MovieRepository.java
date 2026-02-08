package com.example.practice_movie_description_Thu_N.repository;

import com.example.practice_movie_description_Thu_N.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
