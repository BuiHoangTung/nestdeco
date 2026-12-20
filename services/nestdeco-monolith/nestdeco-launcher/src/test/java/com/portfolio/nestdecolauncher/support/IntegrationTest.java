package com.portfolio.nestdecolauncher.support;

import org.junit.jupiter.api.Tag;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest
//@SpringBootTest(properties = "spring.cloud.config.enabled=false")
//@ActiveProfiles("test")
@TestPropertySource("/application-test.properties")
@Tag("integration")
@Import(MySQLTestContainerConfig.class)
public @interface IntegrationTest {}
