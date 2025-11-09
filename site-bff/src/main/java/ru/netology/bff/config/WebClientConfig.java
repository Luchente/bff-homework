// config/WebClientConfig.java
package ru.netology.bff.config;
import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import java.util.concurrent.TimeUnit;
@Configuration
public class WebClientConfig {
    private WebClient build(String baseUrl, int timeoutMs){
        HttpClient http = HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, timeoutMs)
                .doOnConnected(c -> c
                        .addHandlerLast(new ReadTimeoutHandler(timeoutMs, TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(timeoutMs, TimeUnit.MILLISECONDS)));
        return WebClient.builder().baseUrl(baseUrl)
                .clientConnector(new ReactorClientHttpConnector(http)).build();
    }
    @Bean public WebClient usersClient(@Value("${bff.usersBaseUrl}") String baseUrl,
                                       @Value("${bff.timeoutMs}") int t){ return build(baseUrl, t); }
    @Bean public WebClient ordersClient(@Value("${bff.ordersBaseUrl}") String baseUrl,
                                        @Value("${bff.timeoutMs}") int t){ return build(baseUrl, t); }
}
