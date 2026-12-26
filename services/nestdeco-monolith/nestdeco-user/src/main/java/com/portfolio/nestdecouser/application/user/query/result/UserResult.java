package com.portfolio.nestdecouser.application.user.query.result;

import java.time.LocalDate;

public record UserResult(
        String name,
        String phoneNumber,
        String gender,
        LocalDate dob,
        String avatarUrl
) {}
