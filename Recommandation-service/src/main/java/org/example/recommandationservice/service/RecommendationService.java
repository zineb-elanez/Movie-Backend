package org.example.recommandationservice.service;

import org.example.recommandationservice.client.MovieServiceClient;
import org.example.recommandationservice.client.UserServiceClient;
import org.example.recommandationservice.dto.GenreDto;
import org.example.recommandationservice.dto.MovieResponseDto;
import org.example.recommandationservice.dto.UserActionDto;
import org.example.recommandationservice.dto.MovieDto;
import org.example.recommandationservice.dto.MovieDetailsDto;


import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecommendationService {

    private final UserServiceClient userClient;
    private final MovieServiceClient movieClient;

    public RecommendationService(UserServiceClient userClient,
                                 MovieServiceClient movieClient) {
        this.userClient = userClient;
        this.movieClient = movieClient;
    }

    public List<MovieDto> recommendForUser(Long userId) {

        // 1. Récupérer les actions utilisateur (LIKE, FAVORITE)
        List<UserActionDto> actions = userClient.getActionsForUser(userId);
        if (actions.isEmpty()) {
            return List.of(); // rien à recommander si aucune action
        }

        // 2. Calculer des scores par genre
        Map<String, Integer> genreScores = new HashMap<>();

        for (UserActionDto action : actions) {
            MovieDetailsDto movieDetails = movieClient.getMovieDetails(action.getMovieId());
            int weight = getWeight(action.getActionType());

            if (movieDetails.getGenres() != null) {
                for (GenreDto genre : movieDetails.getGenres()) {
                    genreScores.merge(genre.getName(), weight, Integer::sum);
                }
            }
        }

        if (genreScores.isEmpty()) {
            return List.of();
        }

        // 3. Genre préféré = score max
        String topGenre = genreScores.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Action");

        System.out.println("Top genre pour user " + userId + " = " + topGenre);

        // 4. Récupérer des films pour ce genre
        MovieResponseDto movieResponse = movieClient.getMoviesByGenre(topGenre);

        if (movieResponse == null || movieResponse.getResults() == null) {
            return List.of();
        }

        // 5. Retourner la liste brute
        return movieResponse.getResults();
    }

    private int getWeight(String actionType) {
        if (actionType == null) return 1;
        return switch (actionType.toUpperCase()) {
            case "LIKE" -> 3;
            case "FAVORITE" -> 5;
            default -> 1;
        };
    }
}
