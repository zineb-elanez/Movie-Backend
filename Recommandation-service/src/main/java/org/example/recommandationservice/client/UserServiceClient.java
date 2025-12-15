package org.example.recommandationservice.client;

import org.example.recommandationservice.dto.UserActionDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "user-service", url = "http://localhost:8200")
public interface UserServiceClient {

    @GetMapping("/users/{userId}/actions")
    List<UserActionDto> getActionsForUser(@PathVariable("userId") Long userId);
}
