package dev.demo.pipeline;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class HelloControllerTest {
    @Test
    void returnsGreeting() {
        assertThat(new HelloController().hello())
                .containsEntry("message", "Hello from the DevSecOps pipeline!");
    }

    @Test
    void returnsVersion() {
        assertThat(new HelloController().version())
                .containsEntry("version", "1.0.0");
    }

    @Test
    void returnsStatus() {
        assertThat(new HelloController().status())
                .containsEntry("status", "ready");
    }
}
