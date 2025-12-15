package org.example.movieservice.controller;

import org.example.movieservice.dtos.MovieDetailsDto;
import org.example.movieservice.dtos.MovieResponse;
import org.example.movieservice.service.TmdbMovieService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final TmdbMovieService movieService;

    public MovieController(TmdbMovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public MovieResponse getMoviesByGenre(@RequestParam String genre) {
        return movieService.getMoviesByGenreName(genre);
    }

    @GetMapping("/{movieId}")
    public MovieDetailsDto getMovieById(@PathVariable Long movieId) {
        return movieService.getMovieById(movieId);
    }
}

