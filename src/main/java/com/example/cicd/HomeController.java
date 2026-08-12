package com.example.cicd;

import java.net.InetAddress;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() throws Exception {
        return Map.of(
            "message", "Hello from Java Spring Boot CI/CD Pipeline!",
            "hostname", InetAddress.getLocalHost().getHostName()
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "healthy");
    }
}
