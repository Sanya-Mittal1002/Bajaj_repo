package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
public class BfhlController {

    private static final String EMAIL = "yourname@chitkara.edu.in";

    @Autowired
    private BfhlService service;

    @PostMapping("/bfhl")
    public ResponseEntity<ApiResponse> handle(@RequestBody Map<String, Object> body) {

        if (body.size() != 1) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, EMAIL, "Only one key allowed"));
        }

        String key = body.keySet().iterator().next();
        Object value = body.get(key);
        Object result;

        switch (key) {
            case "fibonacci" -> result = service.fibonacci((Integer) value);
            case "prime" -> result = service.prime((List<Integer>) value);
            case "lcm" -> result = service.lcm((List<Integer>) value);
            case "hcf" -> result = service.hcf((List<Integer>) value);
            case "AI" -> result = "Mumbai";
            default -> {
                return ResponseEntity.badRequest()
                        .body(new ApiResponse(false, EMAIL, "Invalid key"));
            }
        }

        return ResponseEntity.ok(new ApiResponse(true, EMAIL, result));
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse> health() {
        return ResponseEntity.ok(new ApiResponse(true, EMAIL, null));
    }
}
