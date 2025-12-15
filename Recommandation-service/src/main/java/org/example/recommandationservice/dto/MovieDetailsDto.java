package org.example.recommandationservice.dto;

import lombok.Data;
import org.example.recommandationservice.dto.GenreDto;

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
