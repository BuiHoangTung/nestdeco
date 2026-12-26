package com.portfolio.nestdecouser.infrastructure.persistence.user;

import com.portfolio.nestdecouser.application.user.query.handler.UserReader;
import com.portfolio.nestdecouser.application.user.query.result.UserResult;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserReaderImpl implements UserReader {
    private final JdbcClient jdbcClient;

    @Override
    public Optional<UserResult> findById(UUID userId) {
        return jdbcClient.sql("""
                SELECT name, phone_number, gender, dob, avatar_key
                FROM users
                WHERE id = :id
                """)
                .param("id", toByte(userId))
                .query((rs, _) -> new UserResult(
                        rs.getString("name"),
                        rs.getString("phone_number"),
                        rs.getString("gender"),
                        rs.getObject("dob", LocalDate.class),
                        rs.getString("avatar_key")
                ))
                .optional();
    }

    private static byte[] toByte(UUID id) {
        return ByteBuffer.allocate(16)
                .putLong(id.getMostSignificantBits())
                .putLong(id.getLeastSignificantBits())
                .array();
    }
}
