// web/GlobalExceptionHandler.java
package ru.netology.bff.web;
import ru.netology.bff.service.UserProfileService;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserProfileService.NotFound.class)
    public ResponseEntity<String> notFound(){ return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found"); }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> upstream(Exception e){
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("Upstream error: " + e.getMessage());
    }
}
