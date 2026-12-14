package dev.demo.pipeline;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from the DevSecOps pipeline!");
    }

    @GetMapping("/api/version")
    public Map<String, String> version() {
        return Map.of("version", "1.0.0");
    }

    @GetMapping("/api/status")
    public Map<String, String> status() {
        return Map.of("status", "ready");
    }
}
