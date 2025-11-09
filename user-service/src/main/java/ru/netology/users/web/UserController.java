// web/UserController.java
package ru.netology.users.web;
import ru.netology.users.model.User;
import ru.netology.users.repo.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepo repo;
    public UserController(UserRepo repo){ this.repo = repo; }
    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable("id") Long id) {
        var u = repo.findById(id);
        return u == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(u);
    }

}
