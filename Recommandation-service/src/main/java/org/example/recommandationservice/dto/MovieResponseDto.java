package org.example.recommandationservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class MovieResponseDto {
    private List<MovieDto> results;
}
