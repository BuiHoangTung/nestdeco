package com.portfolio.nestdecouser.application.user.command;

import com.portfolio.nestdecouser.domain.model.user.Gender;

import java.time.LocalDate;
import java.util.UUID;

public record UpdateUserCommand(
        UUID userId,
        String name,
        Gender gender,
        LocalDate dob,
        String avatarKey
) {}
