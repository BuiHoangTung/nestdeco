package com.portfolio.nestdecolauncher.integration;

import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.UUIDGenerator;
import com.portfolio.nestdecolauncher.support.IntegrationTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@IntegrationTest
@Slf4j
public class UserApplicationServiceIT {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Test
    @Order(1)
    void insertData() {
        UUID id = UserFixtures.insertUser(jdbcTemplate, "Bùi Hoàng Tùng", "0902123321");

        assertThat(count("users")).isEqualTo(1);
    }

    @Test
    @Order(2)
    void startWithCleanUpData() {
        assertThat(count("users")).isZero();
    }

    private int count(String table) {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM `" + table + "`", Integer.class);
    }
}
