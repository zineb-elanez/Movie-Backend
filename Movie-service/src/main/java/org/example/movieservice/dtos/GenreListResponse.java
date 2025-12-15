package org.example.movieservice.dtos;

import lombok.Data;

import java.util.List;


@Data
public class GenreListResponse {
    private List<GenreDto> genres;
}
