package com.portfolio.nestdecouser.application.user.command;

public record CreateUserCommand(
        String name,
        String phoneNumber
) {
}
