package com.portfolio.nestdecolauncher;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
//@ActiveProfiles("test")
@TestPropertySource("/application-test.properties")
public class UserControllerTest {
    @Test
    void test() {
        log.info("Hello, world! from test.");
    }
}
