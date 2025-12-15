package org.example.userservice.controller;

import org.example.userservice.dto.MovieActionRequest;
import org.example.userservice.module.UserAction;
import org.example.userservice.service.UserActionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userId}")
//@CrossOrigin(origins = "*") // pour autoriser ton front localhost:5173
public class UserActionController {

    private final UserActionService service;

    public UserActionController(UserActionService service) {
        this.service = service;
    }

    // FRONT : Like
    @PostMapping("/like")
    public void likeMovie(@PathVariable Long userId,
                          @RequestBody MovieActionRequest request) {
        service.saveAction(userId, request.getMovieId(), "LIKE");
    }

    // FRONT : Favoris
    @PostMapping("/favorite")
    public void favoriteMovie(@PathVariable Long userId,
                              @RequestBody MovieActionRequest request) {
        service.saveAction(userId, request.getMovieId(), "FAVORITE");
    }

    // RecommendationService : récupérer les actions de l'utilisateur
    @GetMapping("/actions")
    public List<UserAction> getUserActions(@PathVariable Long userId) {
        return service.getActionsForUser(userId);
    }
}
