package com.banking.core.aml.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/aml")
public class AmlController {

    @PostMapping("/check")
    public Map<String, Object> check(@RequestBody Map<String, Object> tx) {
        Object a = tx.get("amount");
        double amt = 0.0;
        if (a != null) {
            try { amt = Double.parseDouble(a.toString()); } catch (Exception ignored) { }
        }
        boolean suspicious = amt > 10000;
        return Map.of("suspicious", suspicious, "amount", amt);
    }
}
