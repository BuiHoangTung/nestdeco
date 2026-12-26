package com.portfolio.nestdecouser.application.user.query.result;

import lombok.*;

import java.time.LocalDate;

@Builder
public record UserResult(
        String name,
        String phoneNumber,
        String gender,
        LocalDate dob,
        String avatarUrl
) {}
