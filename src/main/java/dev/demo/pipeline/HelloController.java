package dev.demo.pipeline;

import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private static final Logger LOG = LogManager.getLogger(HelloController.class);

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        LOG.info("Returning demo greeting");
        return Map.of("message", "Hello from the DevSecOps pipeline!");
    }

    @GetMapping("/api/version")
    public Map<String, String> version() {
        return Map.of("version", "1.0.0");
    }
}
