package com.banking.core.aml.controller;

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
