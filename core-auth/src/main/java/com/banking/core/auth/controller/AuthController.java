package com.banking.core.auth.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.Date;
import java.security.Key;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final Key key = Keys.hmacShaKeyFor("replace-with-a-very-long-secret-key-change-in-prod".getBytes());

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String username = body.getOrDefault("username", "user");
        String token = Jwts.builder()
                .setSubject(username)
                .setExpiration(new Date(System.currentTimeMillis() + 24L * 60 * 60 * 1000))
                .signWith(key)
                .compact();
        return Collections.singletonMap("token", token);
    }
}
