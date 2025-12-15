package org.example.recommandationservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class MovieDto {
    private Long id;
    private String title;
    private String overview;
    private Double vote_average;
    private List<Integer> genre_ids;
    private String release_date;
    private String poster_path;
}
