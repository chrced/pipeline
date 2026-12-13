package dev.demo.pipeline;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class HelloControllerTest {
    @Test
    void returnsGreeting() {
        assertThat(new HelloController().hello())
                .containsEntry("message", "Hello from the DevSecOps pipeline!");
    }
}
