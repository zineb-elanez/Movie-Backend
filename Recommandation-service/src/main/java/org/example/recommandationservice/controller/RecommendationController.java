package org.example.recommandationservice.controller;

import org.example.recommandationservice.dto.MovieDto;
import org.example.recommandationservice.service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
@CrossOrigin(origins = "*")
public class RecommendationController {

    private final RecommendationService service;

    public RecommendationController(RecommendationService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public List<MovieDto> recommend(@PathVariable Long userId) {
        return service.recommendForUser(userId);
    }
}
