// repo/UserRepo.java
package ru.netology.users.repo;
import ru.netology.users.model.User;
import org.springframework.stereotype.Repository;
import java.util.Map;
@Repository
public class UserRepo {
    private final Map<Long, User> data = Map.of(
            1L, new User(1L,"Иван Иванов","Москва, Пушкина 1","+7-900-000-00-01","ivan@example.com"),
            2L, new User(2L,"Пётр Петров","СПб, Невский 10","+7-900-000-00-02","petr@example.com")
    );
    public User findById(Long id){ return data.get(id); }
}
