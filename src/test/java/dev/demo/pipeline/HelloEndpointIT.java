package dev.demo.pipeline;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloEndpointIT {
    @Autowired
    private TestRestTemplate client;

    @Test
    void servesJsonGreetingOverHttp() {
        var response = client.getForEntity("/api/hello", String.class);
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getHeaders().getContentType().toString()).startsWith("application/json");
        assertThat(response.getBody()).contains("\"message\":\"Hello from the DevSecOps pipeline!\"");
    }

    @Test
    void servesVersionOverHttp() {
        var response = client.getForEntity("/api/version", String.class);
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getHeaders().getContentType().toString()).startsWith("application/json");
        assertThat(response.getBody()).contains("\"version\":\"1.0.0\"");
    }

    @Test
    void servesStatusOverHttp() {
        var response = client.getForEntity("/api/status", String.class);
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).contains("\"status\":\"ready\"");
    }

    @Test
    void exposesHealth() {
        var response = client.getForEntity("/actuator/health", String.class);
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).contains("\"status\":\"UP\"");
    }
}
