package com.banking.platform.dashboard.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/health")
public class HealthController {
    @GetMapping
    public Map<String,String> status() {
        return Collections.singletonMap("status","UP");
    }
}
