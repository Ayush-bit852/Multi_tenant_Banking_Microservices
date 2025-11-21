package com.banking.platform.dashboard.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class AggregatorController {

    private final WebClient webClient = WebClient.create("http://platform-gateway:8080");

    @GetMapping("/summary")
    public Mono<Map<String, Object>> summary() {
        Mono<Object> customers = webClient.get().uri("/customers").retrieve().bodyToMono(Object.class).onErrorReturn(List.of());
        Mono<Object> accounts = webClient.get().uri("/accounts").retrieve().bodyToMono(Object.class).onErrorReturn(List.of());
        return Mono.zip(customers, accounts).map(tuple -> Map.of("customers", tuple.getT1(), "accounts", tuple.getT2()));
    }
}
