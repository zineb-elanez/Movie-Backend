package org.example.recommandationservice.client;

import org.example.recommandationservice.dto.MovieDetailsDto;
import org.example.recommandationservice.dto.MovieResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "movie-service", url = "http://localhost:8100")
public interface MovieServiceClient {

    @GetMapping("/movies/{movieId}")
    MovieDetailsDto getMovieDetails(@PathVariable("movieId") Long movieId);

    @GetMapping("/movies")
    MovieResponseDto getMoviesByGenre(@RequestParam("genre") String genre);
}
