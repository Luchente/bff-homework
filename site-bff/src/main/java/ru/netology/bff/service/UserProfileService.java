// service/UserProfileService.java
package ru.netology.bff.service;

import org.springframework.beans.factory.annotation.Qualifier;  // <-- добавь импорт
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import ru.netology.bff.clients.dto.*;
import ru.netology.bff.model.UserProfile;

import java.math.BigDecimal;
import java.util.List;

@Service
public class UserProfileService {
    private final WebClient usersClient;
    private final WebClient ordersClient;

    public UserProfileService(
            @Qualifier("usersClient") WebClient usersClient,
            @Qualifier("ordersClient") WebClient ordersClient
    ) {
        this.usersClient = usersClient;
        this.ordersClient = ordersClient;
    }

    public Mono<UserProfile> getProfile(Long userId) {
        Mono<User> userMono = usersClient.get().uri("/api/users/{id}", userId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, r -> Mono.error(new NotFound()))
                .bodyToMono(User.class);

        Mono<List<Order>> ordersMono = ordersClient.get().uri("/api/orders/by-user/{id}", userId)
                .retrieve()
                .bodyToFlux(Order.class)
                .collectList();

        return Mono.zip(userMono, ordersMono).map(t -> {
            var u  = t.getT1();
            var os = t.getT2();
            var total = os.stream().map(Order::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
            var currency = os.stream().findFirst().map(Order::currency).orElse("RUB");
            return new UserProfile(u, os, new UserProfile.Stats(os.size(), total, currency));
        });
    }

    public static class NotFound extends RuntimeException {}
}
