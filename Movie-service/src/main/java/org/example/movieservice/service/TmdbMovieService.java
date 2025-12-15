package org.example.movieservice.service;

import jakarta.annotation.PostConstruct;
import org.example.movieservice.dtos.GenreDto;
import org.example.movieservice.dtos.GenreListResponse;
import org.example.movieservice.dtos.MovieDetailsDto;
import org.example.movieservice.dtos.MovieResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@Service
public class TmdbMovieService {

    private final WebClient webClient;

    @Value("${tmdb.api.key}")
    private String apiKey;

    @Value("${tmdb.language:en-EN}")
    private String language;

    // Map dynamique : "Action" -> 28, "Science Fiction" -> 878, etc.
    private final Map<String, Integer> genreNameToId = new HashMap<>();

    public TmdbMovieService(WebClient tmdbWebClient) {
        this.webClient = tmdbWebClient;
    }

    /**
     * Chargement des genres au démarrage de l'application
     */
    @PostConstruct
    public void loadGenres() {
        GenreListResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/genre/movie/list")
                        .queryParam("api_key", apiKey)
                        .queryParam("language", language)
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        r -> Mono.error(new RuntimeException("Erreur 4xx (genres) : " + r.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        r -> Mono.error(new RuntimeException("Erreur 5xx (genres) : " + r.statusCode())))
                .bodyToMono(GenreListResponse.class)
                .block();

        if (response != null && response.getGenres() != null) {
            for (GenreDto g : response.getGenres()) {
                // on met en lower-case pour faciliter la recherche
                genreNameToId.put(g.getName().toLowerCase(Locale.ROOT), g.getId());
            }
        }

        System.out.println("Genres TMDB chargés : " + genreNameToId);
    }

    /**
     * Récupérer des films par nom de genre (ex: "Action", "Science Fiction")
     */
    public MovieResponse getMoviesByGenreName(String genreName) {
        if (genreName == null || genreName.isBlank()) {
            throw new IllegalArgumentException("Le genre ne doit pas être vide");
        }
//on recupere l'id du genre a partir le nom du genre passer en parametres
        Integer genreId = resolveGenreId(genreName);

        if (genreId == null) {
            throw new IllegalArgumentException("Genre non reconnu côté TMDB : " + genreName);
        }

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/discover/movie")
                        .queryParam("api_key", apiKey)
                        .queryParam("language", language)
                        .queryParam("with_genres", genreId)
                        .queryParam("sort_by", "popularity.desc")
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        r -> Mono.error(new RuntimeException("Erreur 4xx (movies) : " + r.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        r -> Mono.error(new RuntimeException("Erreur 5xx (movies) : " + r.statusCode())))
                .bodyToMono(MovieResponse.class)
                .block();
    }

    /**
     * Essaie différentes manières d'écrire le nom de genre ("Action", "action", "Science Fiction", etc.)
     */
    private Integer resolveGenreId(String genreName) {
        String key = genreName.toLowerCase(Locale.ROOT).trim();

        // direct
        if (genreNameToId.containsKey(key)) {
            return genreNameToId.get(key);
        }
        return null;
    }

    public MovieDetailsDto getMovieById(Long movieId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/movie/{movieId}")
                        .queryParam("api_key", apiKey)
                        .queryParam("language", language)
                        .build(movieId)
                )
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        r -> Mono.error(new RuntimeException("Erreur 4xx (movie details) : " + r.statusCode())))
                .onStatus(HttpStatusCode::is5xxServerError,
                        r -> Mono.error(new RuntimeException("Erreur 5xx (movie details) : " + r.statusCode())))
                .bodyToMono(MovieDetailsDto.class)
                .block();
    }

}
