package io.github.franciscoduo.eventpass;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class EventpassApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void ciMustFail() {
        throw new AssertionError("Falha proposital para testar a CI");
    }
}
