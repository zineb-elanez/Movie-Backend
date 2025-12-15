package org.example.recommandationservice.dto;

import lombok.Data;

import java.util.List;


@Data
public class GenreListResponse {
    private List<GenreDto> genres;
}
