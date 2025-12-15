package org.example.recommandationservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserActionDto {
    private Long id;
    private Long userId;
    private Long movieId;
    private String actionType; // LIKE / FAVORITE
    private LocalDateTime createdAt;
}
