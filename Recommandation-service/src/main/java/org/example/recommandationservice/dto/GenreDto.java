package org.example.recommandationservice.dto;

import lombok.Data;

@Data
public class GenreDto {
    private Integer id; // type Wrapper au cas ou en a null
    private String name;
}
