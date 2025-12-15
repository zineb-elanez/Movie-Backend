package org.example.movieservice.dtos;

import lombok.Data;

import java.util.List;

@Data
public class MovieDetailsDto {
    private Long id;
    private String title;
    private String overview;
    private List<GenreDto> genres;
    private String release_date;
    private String poster_path;
    private Double vote_average;
}
