package com.example.practice_movie_description_Thu_N.controller;

import com.example.practice_movie_description_Thu_N.model.Movie;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;
import com.example.practice_movie_description_Thu_N.repository.MovieRepository;
import com.example.practice_movie_description_Thu_N.service.GeminiService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieRepository movieRepository;

    private final GeminiService geminiService;

    public MovieController(MovieRepository movieRepository, GeminiService geminiService) {
        this.movieRepository = movieRepository;
        this.geminiService = geminiService;
    }

    @GetMapping("")
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable long movieId) {
        return movieRepository.findById((long) movieId).orElse(null);
    }

    @PostMapping("")
    public Movie addNewMovie(@RequestBody Movie movie) throws HttpException, IOException {
        String description = geminiService.generateMovieDescription(movie.getTitle());
        movie.setDescription(description);
        return movieRepository.save(movie);
    }

    @DeleteMapping("/{movieId}")
    public void deleteMovieById(@PathVariable int movieId) {
        movieRepository.deleteById((long) movieId);
    }


}
