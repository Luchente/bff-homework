// web/UserProfileController.java
package ru.netology.bff.web;
import ru.netology.bff.model.UserProfile; import ru.netology.bff.service.UserProfileService;
import org.springframework.web.bind.annotation.*; import reactor.core.publisher.Mono;
@RestController
@RequestMapping("/api/site-bff")
public class UserProfileController {
    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    @GetMapping("/user/{userId}")
    public Mono<UserProfile> get(@PathVariable("userId") Long userId) {
        return service.getProfile(userId);
    }
}

