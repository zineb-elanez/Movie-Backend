package org.example.userservice.service;

import org.example.userservice.module.UserAction;
import org.example.userservice.repositories.UserActionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserActionService {
    private final UserActionRepository repository;

    public UserActionService(UserActionRepository repository) {
        this.repository = repository;
    }

    public void saveAction(Long userId, Long movieId, String type) {
        UserAction action = UserAction.builder()
                .userId(userId)
                .movieId(movieId)
                .actionType(type)
                .createdAt(LocalDateTime.now())
                .build();
        repository.save(action);
    }

    public List<UserAction> getActionsForUser(Long userId) {
        return repository.findByUserId(userId);
    }
}
