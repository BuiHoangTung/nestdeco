package com.portfolio.nestdecolauncher.integration;

import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.impl.TimeBasedEpochGenerator;
import com.portfolio.nestdecouser.domain.model.user.PhoneNumber;
import org.springframework.jdbc.core.JdbcTemplate;

import java.nio.ByteBuffer;
import java.util.UUID;

public class UserFixtures {
    private static final TimeBasedEpochGenerator UUID_V7 = Generators.timeBasedEpochGenerator();

    private UserFixtures() {}

    public static UUID insertUser(JdbcTemplate jdbc, String name, String phone) {
        UUID id = UUID_V7.generate();

        jdbc.update(
                "INSERT INTO users (id, name, phone_number) VALUES (?, ?, ?)",
                toBytes(id),
                name,
                new PhoneNumber(phone).value()
        );
        return id;
    }

    private static byte[] toBytes(UUID uuid) {
        return ByteBuffer.allocate(16)
                .putLong(uuid.getMostSignificantBits())
                .putLong(uuid.getLeastSignificantBits())
                .array();
    }
}
