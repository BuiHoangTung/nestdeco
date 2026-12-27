package com.portfolio.nestdecolauncher.support;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.MySQLContainer;

@TestConfiguration(proxyBeanMethods = false)
public class MySQLTestContainerConfig {

    private static final MySQLContainer<?> MYSQL_CONTAINER = new MySQLContainer<>("mysql:9.7-oraclelinux9")
            .withDatabaseName("nestdeco_monolith")
            .withConfigurationOverride("mysql-conf")
            .withReuse(true);

    static {
        MYSQL_CONTAINER.start();
    }

    @Bean
    @ServiceConnection
    public MySQLContainer<?> mySQLContainer() {
        return MYSQL_CONTAINER;
    }
}
